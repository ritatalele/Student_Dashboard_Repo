let captchaValue = "";

function generateCaptcha() {
  captchaValue = Math.random().toString(36).substring(2, 8).toUpperCase();
  document.getElementById("captchaText").innerText = captchaValue;
}

function validateCaptcha() {
  let input = document.getElementById("captchaInput").value;
  if (input !== captchaValue) {
    alert("Invalid captcha");
    generateCaptcha();
    return false;
  }
  return true;
}
