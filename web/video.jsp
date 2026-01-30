<!DOCTYPE html>
<html>
<head>
  <script type="text/javascript" src="https://cdn.scaledrone.com/scaledrone.min.js"></script>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width">
  <link href="css/style-video.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
  <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
  <script>
  
// Variables
let localStream;
let remoteStream;
let pc;
let room;
let drone;
let recordedChunks = [];
let canvas, ctx;
let animationFrameId;

// ICE servers
const configuration = { iceServers: [{ urls: 'stun:stun.l.google.com:19302' }] };

// Random room name if not in URL
if (!location.hash) {
  const names = ["Rahiman", "Tripaty", "Ajay"];
  location.hash = names[Math.floor(Math.random() * names.length)];
}
const roomHash = location.hash.substring(1);

// Connect to Scaledrone
drone = new ScaleDrone('yiS12Ts5RdNhebyM');
const roomName = 'observable-' + roomHash;

drone.on('open', error => {
  if (error) return console.error(error);
  room = drone.subscribe(roomName);

  room.on('open', error => {
    if (error) console.error(error);
  });

  room.on('members', members => {
    console.log(`Current users in the room: ${members.length}`); // ✅ User count
    if (members.length > 2) {
    // Show blank page with message
    document.body.innerHTML = '';
    document.body.style.backgroundColor = 'white';
    document.body.style.display = 'flex';
    document.body.style.justifyContent = 'center';
    document.body.style.alignItems = 'center';
    document.body.style.height = '100vh';
    document.body.style.margin = '0';

    const message = document.createElement('h4');
    message.style.color = 'red';
    message.style.fontSize = '24px';
    message.textContent = 'User is Currently Busy With Another Call.';
    document.body.appendChild(message);

    // Notify others (optional)
    drone.publish({ room: roomName, message: { action: 'roomFull' } });
    $(".startConsultBtn").prop('disabled', false);  // This enables all buttons with class .startConsultBtn

// Reset consultationStarted state in localStorage to allow new consultations
localStorage.setItem('consultationStarted', 'false');
    return; // ❌ Stop everything else
}

// 2. Only proceed to camera/WebRTC setup if room is not full
// startLocalStream();  // example
// setupWebRTC();       // example


    const isOfferer = members.length === 2;
    startWebRTC(isOfferer);
  });
});

// Send signaling messages
function sendMessage(message) {
  drone.publish({ room: roomName, message });
}

// Start WebRTC connection
function startWebRTC(isOfferer) {
  pc = new RTCPeerConnection(configuration);

  pc.onicecandidate = event => {
    if (event.candidate) sendMessage({ candidate: event.candidate });
  };

  pc.ontrack = event => {
    remoteStream = event.streams[0];
    document.getElementById('remoteVideo').srcObject = remoteStream;
    checkAndStartRecording(); // Check and start recording when remote stream is ready
  };

  navigator.mediaDevices.getUserMedia({ audio: true, video: true })
    .then(stream => {
      localStream = stream;
      document.getElementById('localVideo').srcObject = stream;
      stream.getTracks().forEach(track => pc.addTrack(track, stream));
    }).catch(console.error);

  if (isOfferer) {
    pc.onnegotiationneeded = () => {
      pc.createOffer().then(localDescCreated).catch(console.error);
    };
  }

  let iceCandidateQueue = [];
let remoteDescSet = false;


  room.on('data', (message, client) => {
  if (client.id === drone.clientId) return;

  console.log("Received message:", message);

  if (message.sdp) {
    pc.setRemoteDescription(new RTCSessionDescription(message.sdp)).then(() => {
      remoteDescSet = true;
      if (pc.remoteDescription.type === 'offer') {
        pc.createAnswer().then(localDescCreated).catch(console.error);
      }

      // Now flush queued ICE candidates
      iceCandidateQueue.forEach(candidate => {
        pc.addIceCandidate(candidate).catch(console.error);
      });
      iceCandidateQueue = [];

    }).catch(console.error);
  } else if (message.candidate) {
    const candidate = new RTCIceCandidate(message.candidate);
    if (remoteDescSet) {
      pc.addIceCandidate(candidate).catch(console.error);
    } else {
      iceCandidateQueue.push(candidate);
    }
  } else if (message.chat) {
    showChat(message.chat, false);
  } else if (message.image) {
    showChat(message.image, false, true);
  } else if (message.file) {
    showChat(message.file, false, false, true);
  }
});
}
function createCanvasRecorder(localVideo, remoteVideo) {
  canvas = document.createElement('canvas');
  canvas.width = 1000;
  canvas.height = 600;
  ctx = canvas.getContext('2d');

  function drawVideos() {
    ctx.clearRect(0, 0, canvas.width, canvas.height);

    if (remoteVideo.videoWidth) {
      ctx.drawImage(remoteVideo, 0, 0, canvas.width, canvas.height);
    }
    if (localVideo.videoWidth) {
      ctx.drawImage(localVideo, canvas.width - 300 - 20, 20, 300, 200);
    }

    animationFrameId = requestAnimationFrame(drawVideos);
  }
  drawVideos();
  return canvas.captureStream(30);
}
function localDescCreated(desc) {
  pc.setLocalDescription(desc).then(() => sendMessage({ sdp: pc.localDescription })).catch(console.error);
}
// Toggle chat visibility
function toggleChat() {
  const chat = document.getElementById("chatPanel");
  const isVisible = chat.style.display === "block";
  chat.style.display = isVisible ? "none" : "block";
  console.log(`Chat is now ${isVisible ? 'hidden' : 'visible'}`);
  
  if (!isVisible) {
    document.getElementById("chatNotification").style.display = "none";
    setTimeout(() => document.getElementById("chatInput").focus(), 100);
  }
}

// Send chat on Enter key
function handleChat(event) {
  if (event.key === "Enter") {
    const input = event.target;
    const text = input.value.trim();
    if (text) {
      sendMessage({ chat: text });   // Send to peer
      showChat(text, true);          // Show locally
      input.value = "";              // Clear input
    }
  }
}

// Function to show chat messages
function showChat(content, isLocal, isImage, isFile) {
  const chatMessages = document.getElementById("chatMessages");
  const div = document.createElement("div");
  if (!isLocal && document.getElementById("chatPanel").style.display !== "block") {
    document.getElementById("chatNotification").style.display = "inline-block";
  }
  // If the message is an image, show it
  if (isImage) {
        const img = document.createElement("img");
        img.src = content;  // The base64 string should work directly as the image source
        img.style.maxWidth = "35%";  // Make sure the image is responsive and fits inside the chat box
        img.style.borderRadius = "10px";
        img.style.marginBottom = "10px";  // Add some space below the image
        div.appendChild(img);
      } else if (isFile) {
        const fileBox = document.createElement("div");
        fileBox.className = "file-preview";

        const link = document.createElement("a");
        link.href = content.data;
        link.download = content.name;
        link.target = "_blank";

        // FontAwesome download icon
        const icon = document.createElement("span");
        icon.className = "download-icon";
        icon.innerHTML = "<i class='fas fa-download'></i>"; // FontAwesome download icon

        link.appendChild(icon);  // Attach the icon
        link.appendChild(document.createTextNode(" Download"));  // Append text

        const name = document.createElement("span");
        name.className = "filename";
        name.textContent = content.name;

        fileBox.appendChild(link);
        fileBox.appendChild(name);
        div.appendChild(fileBox);
      } else {
        div.textContent = content;
        div.style.fontFamily = "sans-serif";
        div.style.fontSize = "13px";
        div.style.marginBottom = "4px";
      }

  if (isLocal) {
    // For "Me" (local) messages, align them to the right
    div.style.textAlign = "right";
    div.style.marginLeft = "auto";
    div.style.color = "purple";
  } else {
    // For "Peer" messages, align them to the left
    div.style.textAlign = "left";
    div.style.marginRight = "auto";
  }

  chatMessages.appendChild(div);
  chatMessages.scrollTop = chatMessages.scrollHeight;  // Scroll to bottom
}

// Setup event listeners after DOM content is loaded
    document.addEventListener("DOMContentLoaded", () => {
      const chatInput = document.getElementById("chatInput");
      chatInput.addEventListener("keydown", handleChat);

      const fileUpload = document.getElementById("fileUpload");
      fileUpload.addEventListener("change", function (event) {
        const file = event.target.files[0];
        if (!file) return;

        const reader = new FileReader();
        reader.onload = function (e) {
        const result = e.target.result;
        const isImage = file.type.startsWith("image/");
        const isDoc = file.type === "application/pdf" || file.name.endsWith(".doc") || file.name.endsWith(".docx");

        if (isImage) {
          sendMessage({ image: result });
          showChat(result, true, true);  // Show image
        } else if (isDoc) {
          const fileData = { name: file.name, data: result };
          sendMessage({ file: fileData });
          showChat(fileData, true, false, true);  // Show doc preview
        }
      };
        // Read file as base64 for both image and document
        reader.readAsDataURL(file);
      });
    });

// Listen for Enter key on chat input

setTimeout(function(){
  window.addEventListener('beforeunload', function (e) {
      // Display a confirmation dialog
      var confirmationMessage = 'Are you sure you want to leave this page?';
      (e || window.event).returnValue = confirmationMessage; // Standard method
      window.close()
      hangup();
      return confirmationMessage; // Gecko and Trident
    });
   }, 100)


window.onload = function () {
  document.getElementById("chatInput").addEventListener("keydown", handleChat);
 
};

// Function to handle messages from the remote peer
room.on('data', (message, client) => {
  if (client.id === drone.clientId) 
  return;
});

function fullscreen(){ 
    var fullscreen = document.getElementById("remoteVideo");
        fullscreen.classList.toggle("fullWidth");
   
    var fullscreenaddclass = document.getElementById("fullscreen");
    fullscreenaddclass.classList.toggle("on");
  };
  
function mergeAudio(localStream, remoteStream) {
  const audioContext = new AudioContext();
  const destination = audioContext.createMediaStreamDestination();

  if (localStream) {
    const localSource = audioContext.createMediaStreamSource(localStream);
    localSource.connect(destination);
  }
  if (remoteStream) {
    const remoteSource = audioContext.createMediaStreamSource(remoteStream);
    remoteSource.connect(destination);
  }
  return destination.stream;
}

// Function to start recording automatically when both streams are ready
// let durationInterval; // for live duration
// let durationInterval; // for live duration

function startRecording() {
  if (!localStream || !remoteStream) {
    console.error("Both streams are not ready!");
    return;
  }

  // Create canvas stream for combining local and remote videos
  const videoStream = createCanvasRecorder(document.getElementById('localVideo'), document.getElementById('remoteVideo'));

  // Merge local and remote audio tracks
  const audioStream = mergeAudio(localStream, remoteStream);

  // Create a final stream combining both video and audio tracks
  const finalStream = new MediaStream([
    ...videoStream.getVideoTracks(),
    ...audioStream.getAudioTracks()
  ]);

  // Initialize MediaRecorder with the final stream
  const recorder = new MediaRecorder(finalStream, { mimeType: 'video/webm' });
  recordedChunks = [];

  // Variables for live duration tracking
  let startTime = Date.now();

  // Event listener for when data is available
  recorder.ondataavailable = event => {
    if (event.data.size > 0) recordedChunks.push(event.data);
  };

  // Event listener for when recording stops
  recorder.onstop = handleRecordingStop;

  // Start recording
  recorder.start();

  // Disable start and enable stop button only if they exist
  document.getElementById('startRecording').disabled = true;
  document.getElementById('stopRecording').disabled = false;

  // Store the recorder globally for stopping it later
  window.localRecorder = recorder;
  console.log("Recording started...");

  // Start an interval to update the duration every second
  durationInterval = setInterval(() => {
    const elapsedTime = Date.now() - startTime;
    const minutes = Math.floor(elapsedTime / 60000);
    const seconds = Math.floor((elapsedTime % 60000) / 1000);
    document.getElementById('duration').textContent = `${minutes}:${seconds < 10 ? '0' : ''}${seconds}`;
  }, 1000); // Update every 1 second
}
const newWindow = window.open('http://example.com', 'example');
// After some action or timeout
newWindow.close()
// Stop media tracks and close connection
function hangup() {
	
  if (localStream) {
    localStream.getTracks().forEach(track => track.stop());
  }
  if (remoteStream) {
    remoteStream.getTracks().forEach(track => track.stop());
  }
  if (pc) {
    pc.close();
  }
  setTimeout(function(){window.close()}, 500)
  stopRecording();

  // Clear the body and show a white background with message
  document.body.style.backgroundColor = '#ffffff';
  document.body.innerHTML = `
    <div style="display: flex; flex-direction: column; align-items: center; justify-content: center; height: 100vh; font-family: sans-serif; color: #333;">
      <h1>Session Completed</h1>
      <p>Thank you for your consultation.</p>
    </div>
  `;
  
    setTimeout(function(){window.close()}, 500)
  ;
  $(".startConsultBtn").prop('disabled', false);  // This enables all buttons with class .startConsultBtn
    localStorage.setItem('consultationStarted', 'false');
    window.opener.location.reload();

}


function stopRecording() {
  if (window.localRecorder) {
    // Stop the recorder
    window.localRecorder.stop();
    
    // Disable stop button and enable start button
    document.getElementById('startRecording').disabled = false;
    document.getElementById('stopRecording').disabled = true;

    // Cancel any ongoing animation frame
    cancelAnimationFrame(animationFrameId);

    // Optionally, you can display a confirmation message or an alert
    console.log("Recording stopped manually.");
  } else {
    console.log("No recorder available to stop.");
  }
}

function handleRecordingStop() {
  const blob = new Blob(recordedChunks, { type: 'video/webm' });
  const url = URL.createObjectURL(blob);

  // Create a link to download the recorded video
  const a = document.createElement('a');
  a.href = url;
  a.download = 'merged-recording.webm';
  
  // Append the link, trigger the click event, and then remove the link
  document.body.appendChild(a);
  a.click();
  document.body.removeChild(a);

  // Clear the recorded chunks and stop the interval for updating duration
  recordedChunks = [];
  clearInterval(durationInterval);
  console.log("Recording file ready and downloaded.");
}


// Check and start recording
function checkAndStartRecording() {
  if (remoteStream && localStream) {
    startRecording();
  }
}

// Button event listeners for manual control
// document.addEventListener('DOMContentLoaded', function() {
//   // Your existing code goes here
//   // document.getElementById('startRecording').addEventListener('click', startRecording);
//   // document.getElementById('stopRecording').addEventListener('click', stopRecording);
//   const chatInput = document.getElementById("chatInput");
//   const imageUpload = document.getElementById("chatInput");
// });

// let localStream; // Assuming you have a reference to the local stream

function toggle_video() {
    const videoTracks = localStream.getVideoTracks();
    if (videoTracks.length === 0) return;

    const svg = document.getElementById('mute-video');

    // Toggle all video tracks
    const isNowMuted = !videoTracks[0].enabled;
    videoTracks.forEach(track => track.enabled = isNowMuted);

    // Toggle class on SVG to switch icon and background
    svg.classList.toggle('muted', !isNowMuted); // Apply muted class if video is OFF
  }
  // function toggle_audio() {
  //   const audioTracks = localStream.getAudioTracks();
  //   if (audioTracks.length === 0) return;

  //   const svg = document.getElementById('mute-audio');

  //   // Toggle all video tracks
  //   const isNowMuted = !audioTracks[0].enabled;
  //   audioTracks.forEach(track => track.enabled = isNowMuted);

  //   // Toggle class on SVG to switch icon and background
  //   svg.classList.toggle('muted', !isNowMuted); // Apply muted class if audio is OFF
  // }
  function toggle_audio() {
  const audioTracks = localStream.getAudioTracks();
  if (audioTracks.length === 0) return;

  const track = audioTracks[0];
  const wasEnabled = track.enabled;

  // Toggle mute state
  track.enabled = !wasEnabled;

  // Get the SVG elements
  const svg = document.getElementById('mute-audio');
  const onIcon = svg.querySelector('.on');
  const offIcon = svg.querySelector('.off');

  // Show/hide icons based on new state
  if (track.enabled) {
    // Audio is ON → Show unmuted icon
    onIcon.style.display = 'block';
    offIcon.style.display = 'none';
  } else {
    // Audio is OFF → Show muted icon
    onIcon.style.display = 'none';
    offIcon.style.display = 'block';
  }
}

function toggle_icon(iconId) {
  const icon = document.getElementById(iconId);
  const onPath = icon.querySelector('.on');
  const offPath = icon.querySelector('.off');

  if (onPath && offPath) {
    onPath.style.display = onPath.style.display === 'none' ? 'block' : 'none';
    offPath.style.display = offPath.style.display === 'none' ? 'block' : 'none';
  }
}

let consultationStateInterval;

window.onload = function() {
  consultationStateInterval = setInterval(function() {
    if (localStorage.getItem('consultationStarted') === 'true') {
      localStorage.setItem('consultationStarted', 'false');
      console.log('Consultation ended automatically (via interval).');
    }
  }, 5000); // Check every 5 seconds
};

// When you want to stop this periodic checking, use clearInterval
function stopPeriodicUpdates() {
  clearInterval(consultationStateInterval);
  console.log('Periodic consultation state updates stopped.');
}

  </script>
</head>
<body>
  <div class="copy">Send your URL to Start a Video Call</div>
  <button id="duration">00:00</button> <!-- The duration button -->

  <video id="localVideo" autoplay muted class="localDisplay" style="top: 65px !important;"></video>
  <video id="remoteVideo" autoplay style="position: relative"></video>
  <div id="icons" class="active">
    <!-- Existing Icons -->
    <svg id="mute-audio" xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="-10 -10 68 68" onclick="toggle_audio()">
      <title>Mute audio</title>
      <circle cx="24" cy="24" r="34"></circle>
<!-- Mic ON (Unmute) -->
<path class="on" style="display: block;" transform="scale(0.6), translate(17,18)"
  d="M24 28c3.31 0 6-2.69 6-6V10c0-3.31-2.69-6-6-6s-6 2.69-6 6v12c0 3.31 2.69 6 6 6zm10.6-6c0 6-5.08 10.2-10.6 10.2S13.4 28 13.4 22H10c0 6.83 5.45 12.47 12 13.44V42h4v-6.56C33.55 34.47 39 28.83 39 22h-4.4z"
  fill="white" />

<!-- Mic OFF (Mute with slash) -->
<path class="off" style="display: none;" transform="scale(0.6), translate(17,18)"
  d="M38 22h-3.4c0 1.49-.31 2.87-.87 4.1l2.46 2.46C37.33 26.61 38 24.38 38 22zm-8.03.33c0-.11.03-.22.03-.33V10c0-3.32-2.69-6-6-6s-6 2.68-6 6v.37l11.97 11.96zM8.55 6L6 8.55l12.02 12.02v1.44c0 3.31 2.67 6 5.98 6 .45 0 .88-.06 1.3-.15l3.32 3.32c-1.43.66-3 1.03-4.62 1.03-5.52 0-10.6-4.2-10.6-10.2H10c0 6.83 5.44 12.47 12 13.44V42h4v-6.56c1.81-.27 3.53-.9 5.08-1.81L39.45 42 42 39.46 8.55 6z"
  fill="white" />
    </svg>
    <svg id="mute-video" xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="-10 -10 68 68" onclick="toggle_video()">
      <title>Mute video</title>
      <circle cx="24" cy="24" r="34"></circle>
    
      <!-- Video ON icon -->
      <path class="on" transform="scale(0.6), translate(17,18)"
            d="M10 10h16v6l8-6v20l-8-6v6H10z" fill="white"></path>
    
      <!-- Video OFF icon -->
      <path class="off" transform="scale(0.6), translate(17,18)"
            d="M10 10h3.17L30 26.83V30H10z 
               M35 12l-5 3.75V17l5 3.75V12z 
               M6 6L4.59 7.41 32.59 35.41 34 34z"
            fill="white"></path>
    </svg>
     <svg id="fullscreen" onclick="fullscreen()" xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="-10 -10 68 68">
      <circle cx="24" cy="24" r="34">
        <title>Enter fullscreen</title>
      </circle>
      <path class="on" transform="scale(0.8), translate(7,6)" d="M10 32h6v6h4V28H10v4zm6-16h-6v4h10V10h-4v6zm12 22h4v-6h6v-4H28v10zm4-22v-6h-4v10h10v-4h-6z" fill="white"></path>
      <path class="off" transform="scale(0.8), translate(7,6)" d="M14 28h-4v10h10v-4h-6v-6zm-4-8h4v-6h6v-4H10v10zm24 14h-6v4h10V28h-4v6zm-6-24v4h6v6h4V10H28z" fill="white"></path>
    </svg>
    <!-- SVG Chat Button -->
    <div id="chatPanel" style="display: none; position: fixed; right: 20px; bottom: 65px; width: 300px; height: 345px; background: white; border: 1px solid #ccc; box-shadow: 0 4px 12px rgba(0,0,0,0.3); z-index: 1000; padding: 10px; border-radius: 8px;">
      <h4 style="margin: 0 0 10px;">Chat</h4> 
      <div id="chatMessages" style="height: 80%; overflow-y: auto; background: #f4f4f4; padding: 5px; border: 1px solid #ddd;"></div>
    
      <div style="display: flex; align-items: center; margin-top: 0px;">
        <input type="text" id="chatInput" placeholder="Type a message..." 
               style="flex: 1; box-sizing: border-box; border-radius: 10px; height: 27px; padding: 5px; margin-bottom: 10px;" />
        
        <label for="fileUpload" style="margin-left: 8px; cursor: pointer;margin-top: 9px !important;">
          <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24">
            <path fill="#0078D4" d="M5 20h14a2 2 0 0 0 2-2v-6h-2v6H5V6h6V4H5a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2Zm7-3 5-5h-3V4h-4v8H7l5 5Z"/>
          </svg>
        </label>
      
        <input type="file" id="fileUpload" style="display: none;" accept="image/*,.pdf,.doc,.docx" />
      </div>
      
    </div>
<div style="bottom: 20px; right: 20px; z-index: 1000;">
  <div style="position: relative; display: inline-block;">
    <!-- Chat Button -->
    <svg id="chatButton" onclick="toggleChat()" xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="0 0 48 48" style="cursor: pointer;">
      <circle cx="24" cy="24" r="24" fill="#0078D4" />
      <path d="M12 16h24v12H18l-6 6V16z" fill="white" />
    </svg>
    <span id="chatNotification" style="display: none; position: absolute;top: 4px;right: 4px;width: 10px; height: 10px;background-color: red; border-radius: 50%;"></span>
    <span id="fileNotification" style="display: none; position: absolute;top: 4px;right: 4px;width: 10px; height: 10px;background-color: red; border-radius: 50%;"></span>
  </div>
</div>

    <svg id="hangup" class="hidden" xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="-10 -10 68 68" onclick="self.hangup()">
      <circle cx="24" cy="24" r="34">
        <title>Hangup</title>
      </circle>
      <path transform="scale(0.7), translate(11,10)" d="M24 18c-3.21 0-6.3.5-9.2 1.44v6.21c0 .79-.46 1.47-1.12 1.8-1.95.98-3.74 2.23-5.33 3.7-.36.35-.85.57-1.4.57-.55 0-1.05-.22-1.41-.59L.59 26.18c-.37-.37-.59-.87-.59-1.42 0-.55.22-1.05.59-1.42C6.68 17.55 14.93 14 24 14s17.32 3.55 23.41 9.34c.37.36.59.87.59 1.42 0 .55-.22 1.05-.59 1.41l-4.95 4.95c-.36.36-.86.59-1.41.59-.54 0-1.04-.22-1.4-.57-1.59-1.47-3.38-2.72-5.33-3.7-.66-.33-1.12-1.01-1.12-1.8v-6.21C30.3 18.5 27.21 18 24 18z" fill="white"></path>
    </svg>

    

    <!-- New Recording Button -->
   
    <button id="startRecording" style="display: none;">Start Recording</button>
    <button id="stopRecording" disabled="true" onclick="stopRecording()" style="display: none;">Stop Recording</button>


  </div>

  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>
  <!-- <script src="js/script.js"></script> -->
  <!--<script src="secure.js"></script>-->
  <style>
    #mute-video {
      cursor: pointer;
      transition: background-color 0.3s ease;
      border-radius: 50%;
    }

    #mute-video circle {
      fill: transparent;
      transition: fill 0.3s ease;
    }

    /* Active (muted) state: blue background */
    /* #mute-video.muted circle {
      fill: #407cf7;
    } */

    /* Hide one of the icons based on state */
    #mute-video .on {
      display: inline;
    }

    #mute-video.muted .on {
      display: none;
    }

    #mute-video .off {
      display: none;
    }

    #mute-video.muted .off {
      display: inline;
    }
    #mute-video {
      cursor: pointer;
      transition: background-color 0.3s ease;
      border-radius: 50%;
    }

    #mute-video circle {
      fill: transparent;
      transition: fill 0.3s ease;
    }

    /* Active (muted) state: blue background */

    #mute-audio .on {
  display: inline;
}
#mute-audio.muted .on {
  display: none;
}

#mute-audio .off {
  display: none;
}
#mute-audio.muted .off {
  display: inline;
}

#mute-audio circle {
  fill: transparent;
  transition: fill 0.3s ease;
}
#mute-audio.muted circle {
  fill: #407cf7 !important;
}

    svg {
      cursor: pointer;
      border-radius: 50%;
      transition: background-color 0.3s ease;
    }

    svg circle {
      fill: transparent;
      transition: fill 0.3s ease;
    }

    /* Highlight background when muted */
    svg.muted circle {
      fill: #407cf7;
    }

    /* Icon state visibility */
    svg .on {
      display: inline;
    }

    svg.muted .on {
      display: none;
    }

    svg .off {
      display: none;
    }

    svg.muted .off {
      display: inline;
    }
    #duration{
      margin-left: 2%;
      color: red;
      border: 2px solid gray;
      border-radius: 4px;
      margin-top: 3px;
      margin-bottom: 3px;
    }
    #chatButton:hover circle {
    fill: #407cf7;
  }
  .file-preview {
      border: 1px solid #ddd;
      padding: 8px;
      border-radius: 8px;
      background-color: #f9f9f9;
      margin-bottom: 8px;
      font-family: sans-serif;
      font-size: 13px;
    }

    .file-preview a {
      text-decoration: none;
      color: #0984e3;
      font-weight: bold;
    }

    .file-preview .filename {
      display: block;
      margin-top: 4px;
    }

    /* Styling for the download icon */
    .download-icon {
      margin-right: 8px;
      font-size: 18px;
    }
  </style>
</body>
</html>
