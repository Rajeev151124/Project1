


function toggleMethodArguments( e, a ) {
  if ( a && a.nextSibling &&
    typeof a.nextSibling.innerHTML != "undefined" &&
    typeof showHelpTip != "undefined" ) {
  
    showHelpTip( e, a.nextSibling.innerHTML );
    
  }
}
  
