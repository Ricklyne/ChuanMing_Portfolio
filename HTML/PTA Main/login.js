document.getElementById('loginForm').addEventListener('submit', function(event) {
    event.preventDefault();
    
    var email = document.getElementsByName('email')[0].value;
    var password = document.getElementsByName('password')[0].value;
    
    //NOTE!!! Dummy authentication, change to the proper authentication when available
    //TODO parent login redirects to parent page. Teacher login redirects to Teacher page
    if (email === 'user@example.com' && password === 'pass') {
      alert('Login Successful');
    } else {
      alert('Invalid email or password');
    }
  });