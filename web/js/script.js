// // Generate random room name if needed
// if (!location.hash) {
//   var abc=["Rahiman","Tripaty","Ajay"];
//   location.hash = abc[0];
// }
// const roomHash = location.hash.substring(1);

// // TODO: Replace with your own channel ID
// const drone = new ScaleDrone('yiS12Ts5RdNhebyM');
// // Room name needs to be prefixed with 'observable-'
// const roomName = 'observable-' + roomHash;
// const configuration = {
//   iceServers: [{
//     urls: 'stun:stun.l.google.com:19302'
//   }]
// };
// let room;
// let pc;


// function onSuccess() {};
// function onError(error) {
//   console.error(error);
// };

// drone.on('open', error => {
//   if (error) {
//     return console.error(error);
//   }
//   room = drone.subscribe(roomName);
//   room.on('open', error => {
//     if (error) {
//       onError(error);
//     }
//   });
//   // We're connected to the room and received an array of 'members'
//   // connected to the room (including us). Signaling server is ready.
//   room.on('members', members => {
//     console.log('MEMBERS', members);
//     // If we are the second user to connect to the room we will be creating the offer
//     const isOfferer = members.length === 2;
//     startWebRTC(isOfferer);
//   });
// });

// // Send signaling data via Scaledrone
// function sendMessage(message) {
//   drone.publish({
//     room: roomName,
//     message
//   });
// }

// function startWebRTC(isOfferer) {
//   pc = new RTCPeerConnection(configuration);

//   // 'onicecandidate' notifies us whenever an ICE agent needs to deliver a
//   // message to the other peer through the signaling server
//   pc.onicecandidate = event => {
//     if (event.candidate) {
//       sendMessage({'candidate': event.candidate});
//     }
//   };

//   // If user is offerer let the 'negotiationneeded' event create the offer
//   if (isOfferer) {
//     pc.onnegotiationneeded = () => {
//       pc.createOffer().then(localDescCreated).catch(onError);
//     }
//   }

//   // When a remote stream arrives display it in the #remoteVideo element
//   pc.ontrack = event => {
//     const stream = event.streams[0];
//     if (!remoteVideo.srcObject || remoteVideo.srcObject.id !== stream.id) {
//       remoteVideo.srcObject = stream;
//     }
//   };

//   navigator.mediaDevices.getUserMedia({
//     audio: true,
//     video: true,
//   }).then(stream => {
//     // Display your local video in #localVideo element
//     localStream = stream;
//     localVideo.srcObject = stream;
//     // Add your stream to be sent to the conneting peer
//     stream.getTracks().forEach(track => pc.addTrack(track, stream));

    
//   }, onError);

//   // Listen to signaling data from Scaledrone
//  room.on('data', (message, client) => {
//     if (client.id === drone.clientId) {
//         return; // Ignore our own messages
//     }

//     if (message.sdp) {
//         console.log("Received SDP:", message.sdp);

//         if (!pc) {
//             console.error("PeerConnection is not initialized!");
//             return;
//         }

//         pc.setRemoteDescription(new RTCSessionDescription(message.sdp))
//             .then(() => {
//                 console.log("Remote description set successfully.");
//                 if (pc.remoteDescription.type === 'offer') {
//                     pc.createAnswer()
//                         .then(localDescCreated)
//                         .catch(onError);
//                 }
//             })
//             .catch(error => {
//                 console.error("Error setting remote description:", error);
//             });
//     } else if (message.candidate) {
//         pc.addIceCandidate(new RTCIceCandidate(message.candidate))
//             .then(() => console.log("ICE candidate added successfully."))
//             .catch(onError);
//     }
// });

 
// }

// function localDescCreated(desc) {
//   pc.setLocalDescription(
//     desc,
//     () => sendMessage({'sdp': pc.localDescription}),
//     onError
//   );
// }
  
//   // option icon start here 
//   document.getElementById("hangup").addEventListener("click", function(){ 
//     window.close();
//   });
//   function fullscreen(){ 
//     var fullscreen = document.getElementById("remoteVideo");
//         fullscreen.classList.toggle("fullWidth");
   
//     var fullscreenaddclass = document.getElementById("fullscreen");
//     fullscreenaddclass.classList.toggle("on");
//   };


// var toggle_icon = function(icon_id){
//   mute_audio_icon = document.getElementById(icon_id);
//   if (mute_audio_icon.classList.contains('on')) {
//     mute_audio_icon.classList.remove('on');
//   }else {
//     mute_audio_icon.classList.add('on');
//   }
// }

// function toggle_audio(){
//   var audioTracks = localStream.getAudioTracks();
//   if (audioTracks.length === 0) {
//     return;
//   }

//   audioTracks.forEach((track, i) => {
//     track.enabled = !track.enabled;
//   });
//   toggle_icon('mute-audio');
// }

// function toggle_video(){
//   var videoTracks = localStream.getVideoTracks();
//   if (videoTracks.length === 0) {
//     return;
//   }

//   videoTracks.forEach((track, i) => {
//     track.enabled = !track.enabled;
//   });
//   toggle_icon('mute-video');
// }
//  // option icon start here 
  
// //Recording started 
// let localRecorder;
// let recordedChunks = [];
// let canvasStream;
// let audioStream;
// let finalStream;
// let canvas, ctx;
// let animationFrameId;

// // Function to create a hidden canvas for video merging
// function createCanvasRecorder(localVideo, remoteVideo) {
//     // Create canvas and set dimensions
//     canvas = document.createElement("canvas");
//     canvas.width = 1000;
//     canvas.height = 600;
//     ctx = canvas.getContext("2d");

//     function drawVideos() {
//         ctx.clearRect(0, 0, canvas.width, canvas.height);

//         // Draw remote video as full background
//         if (remoteVideo.videoWidth > 0 && remoteVideo.videoHeight > 0) {
//             ctx.drawImage(remoteVideo, 0, 0, canvas.width, canvas.height);
//         }

//         // Draw local video as a small overlay
//         if (localVideo.videoWidth > 0 && localVideo.videoHeight > 0) {
//             let smallWidth = 300;
//             let smallHeight = 200;
//             ctx.drawImage(localVideo, canvas.width - smallWidth - 20, 20, smallWidth, smallHeight);
//         }

//         animationFrameId = requestAnimationFrame(drawVideos);
//     }

//     drawVideos();

//     return canvas.captureStream(30); // 30 FPS
// }

// // Function to merge audio from both streams
// function mergeAudio(localStream, remoteStream) {
//     let audioContext = new AudioContext();
//     let destination = audioContext.createMediaStreamDestination();

//     if (localStream) {
//         let localAudioSource = audioContext.createMediaStreamSource(localStream);
//         localAudioSource.connect(destination);
//     }

//     if (remoteStream) {
//         let remoteAudioSource = audioContext.createMediaStreamSource(remoteStream);
//         remoteAudioSource.connect(destination);
//     }

//     return destination.stream;
// }

// // Start recording
// function startRecording() {
//     if (!localStream || !remoteVideo.srcObject) {
//         console.error("Streams are not ready!");
//         return;
//     }

//     // Create video canvas stream
//     canvasStream = createCanvasRecorder(document.getElementById("localVideo"), document.getElementById("remoteVideo"));

//     // Merge audio tracks
//     audioStream = mergeAudio(localStream, remoteVideo.srcObject);

//     // Combine video and audio streams
//     finalStream = new MediaStream([
//         ...canvasStream.getVideoTracks(),
//         ...audioStream.getAudioTracks()
//     ]);

//     localRecorder = new MediaRecorder(finalStream, { mimeType: "video/webm" });

//     localRecorder.ondataavailable = event => {
//         if (event.data.size > 0) {
//             recordedChunks.push(event.data);
//         }
//     };

//     localRecorder.onstop = () => {
//         cancelAnimationFrame(animationFrameId);

//         let blob = new Blob(recordedChunks, { type: "video/webm" });
//         let url = URL.createObjectURL(blob);
//         let a = document.createElement("a");
//         a.href = url;
//         a.download = "merged-recording.webm";
//         document.body.appendChild(a);
//         a.click();
//         document.body.removeChild(a);
//     };

//     localRecorder.start();
//     document.getElementById('startRecording').disabled = true;
//     document.getElementById('stopRecording').disabled = false;
//     console.log("Recording started...");
// }

// // Stop recording
// function stopRecording() {
//     if (localRecorder) {
//         localRecorder.stop();
//          document.getElementById('startRecording').disabled = false;
//           document.getElementById('stopRecording').disabled = true;
//         console.log("Recording stopped...");
//     }
// }

// // Add event listeners to buttons
// document.getElementById("startRecording").addEventListener("click", startRecording);
// document.getElementById("stopRecording").addEventListener("click", stopRecording);

// // chat option

// function toggleChat() {
//   const chat = document.getElementById("chatPanel");
//   const isVisible = chat.style.display === "block";
//   chat.style.display = isVisible ? "none" : "block";
//   console.log(`Chat is now ${isVisible ? 'hidden' : 'visible'}`); // Log visibility status
  
//   if (!isVisible) {
//     setTimeout(() => document.getElementById("chatInput").focus(), 100);
//   }
// }

// // Send chat on Enter key
// function handleChat(event) {
//   if (event.key === "Enter") {
//     console.log("enter")
//     const input = event.target;
//     const text = input.value.trim();
//     if (text) {
//       console.log("if",text)
//       sendMessage({ chat: text });   // Send to peer
//       showChat(text, true);          // Show locally
//       input.value = "";              // Clear input
//     }
//   }
// }

// // Function to show chat messages
// function showChat(msg, isLocal, isImage) {
//   console.log("msg", msg)
//   const chatMessages = document.getElementById("chatMessages");
//   const div = document.createElement("div");

//   // If the message is an image, show it
//   if (isImage) {
//     const img = document.createElement("img");
//     img.src = msg;  // The base64 string should work directly as the image source
//     img.style.maxWidth = "35%";  // Make sure the image is responsive and fits inside the chat box
//     img.style.borderRadius = "10px";
//     img.style.marginBottom = "10px";  // Add some space below the image
//     div.appendChild(img);
//   } else {
//     div.textContent = (isLocal ? " " : " ") + msg;
//     div.style.marginBottom = "4px";
//     div.style.fontFamily = "sans-serif";
//     div.style.fontSize = "13px";
//     div.style.color = "black";
//   }

//   if (isLocal) {
//     // For "Me" (local) messages, align them to the right
//     div.style.textAlign = "right";
//     div.style.marginLeft = "auto";
//     div.style.color = "purple";
//   } else {
//     // For "Peer" messages, align them to the left
//     div.style.textAlign = "left";
//     div.style.marginRight = "auto";
//   }

//   chatMessages.appendChild(div);
//   chatMessages.scrollTop = chatMessages.scrollHeight;  // Scroll to bottom
// }

// // Handle image upload
// document.getElementById("imageUpload").addEventListener("change", function(event) {
//   const file = event.target.files[0];
//   if (file) {
//     const reader = new FileReader();
//     reader.onload = function(e) {
//    const base64Image = e.target.result; // Get the base64 string of the image
//    console.log("Sending image:", base64Image); // Log base64 string for debugging
//    sendMessage({ image: base64Image });  // Send the base64 image to the remote peer
//    showChat(base64Image, true, true);    // Show image in local chat
// }
//     reader.readAsDataURL(file);
//   }
// // });

// // Listen for Enter key on chat input
// window.onload = function () {
//   document.getElementById("chatInput").addEventListener("keydown", handleChat);
// };

// // Function to handle messages from the remote peer
// room.on('data', (message, client) => {
//   if (client.id === drone.clientId) return; // Don't process messages from the same client
  
//   console.log("Received message:", message);  // Debugging line to inspect incoming message
  
//   if (message.chat) {
//     // Display chat message
//     showChat(message.chat, false);
//   } else if (message.image) {
//     // Display image message
//     showChat(message.image, false, true); // Show image in remote chat
//   }
// });