document.addEventListener('DOMContentLoaded', function() {
  // grab the first form on the page
  var loginForm = document.querySelector('form');
  if (!loginForm) return;

  loginForm.addEventListener('submit', function(e) {
    e.preventDefault();

    var emailInput = loginForm.querySelector('input[name="email"]');
    var passInput = loginForm.querySelector('input[name="password"]');
    var email = (emailInput && emailInput.value || '').trim();
    var password = (passInput && passInput.value) || '';

    if (!email || !password) {
      alert('Please enter email and password');
      return;
    }

    var users;
    try {
      users = JSON.parse(localStorage.getItem('signupinfo') || '[]');
    } catch (err) {
      users = [];
    }

    var found = null;
    for (var i = 0; i < users.length; i++) {
      if (users[i].email === email && users[i].password === password) {
        found = users[i];
        break;
      }
    }

    if (found) {
      var logs;
      try {
        logs = JSON.parse(localStorage.getItem('loginfo') || '[]');
      } catch (err) {
        logs = [];
      }
      logs.push({ email: email, ts: new Date().toISOString() });
      localStorage.setItem('loginfo', JSON.stringify(logs));

      // Save current user info (email + parking color) so other pages can read it
      try {
        var currentUser = { email: email, parkingColor: (found.parkingColor || '') };
        localStorage.setItem('currentUser', JSON.stringify(currentUser));
      } catch (e) { /* ignore storage errors */ }

      // go to dashboard
      window.location = 'dashboard.html';
    } else {
      alert('Invalid email or password. Make sure you signed up first.');
    }
  });
});
