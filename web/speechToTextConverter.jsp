<!DOCTYPE html>
<html>
<head>
    <title>Speech to Text Web Application</title>
</head>
<body>
    <h2>Speak and Convert to Text</h2>
    <textarea id="speechText" rows="10" cols="80" placeholder="Your transcribed text will appear here..."></textarea>
    <br>
    <button id="startButton">Start Listening</button>
    <button id="stopButton" disabled>Stop Listening</button>

    <script>
        let recognition;
        if ('webkitSpeechRecognition' in window) {//alert("====start=2==");
            recognition = new webkitSpeechRecognition();
            recognition.continuous = true;
            recognition.interimResults = true;
            recognition.lang = 'en-US';
          //  alert("====start=3==");
            recognition.onresult = function(event) {//alert("====start===4");
                let interimTranscript = '';
                for (let i = event.resultIndex; i < event.results.length; ++i) {//alert("====start=5==");
                    if (event.results[i].isFinal) {//alert("====start==6=");
                        document.getElementById('speechText').value += event.results[i][0].transcript + '\n';
                    } else {//alert("====start===7");
                        interimTranscript += event.results[i][0].transcript;
                    }
                }
            };

            recognition.onerror = function(event) {//alert("====start==8=");
                console.error('Speech recognition error:', event.error);
            };

            document.getElementById('startButton').addEventListener('click', () => {//alert("====start===");
                recognition.start();//alert("====start==1=");
                document.getElementById('startButton').disabled = true;
                document.getElementById('stopButton').disabled = false;
            });

            document.getElementById('stopButton').addEventListener('click', () => {
                recognition.stop();
                document.getElementById('startButton').disabled = false;
                document.getElementById('stopButton').disabled = true;
            });
        } else {//alert("====start===9");
            alert('Speech recognition not supported in this browser. Please use Chrome.');
        }
    </script>
</body>
</html>
