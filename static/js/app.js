function showLogin(){
    document.getElementById('login-form').style.display = 'block';
    document.getElementById('register-form').style.display = 'none';
}

function showRegister(){
    document.getElementById('login-form').style.display = 'none';
    document.getElementById('register-form').style.display = 'block';
}

async function register(event) {
    event.preventDefault();
    const names = document.getElementById('reg-names').value;
    const surnames = document.getElementById('reg-surnames').value;
    const email = document.getElementById('reg-email').value;
    const phone = document.getElementById('reg-phone').value;
    const role = document.getElementById('reg-role').value;
    const password = document.getElementById('reg-password').value;

    try {
        const response = await fetch('/register',{
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({names, surnames, email, phone, role, password})
        });

        const result = await response.json();
        
        if (response.ok) {
            alert('Registro realizado exitosamente');
            showLogin();
        } else {
            alert('Error: ' + result.error)
        }


    } catch (error) {
        alert('Error: ' + result.error); 
    }

}