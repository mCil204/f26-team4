<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Profile | CleanSweep</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="../style.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" defer></script>
  </head> 

  <body> 
 <body class="d-flex flex-column min-vh-100">
    <header>
    <nav class="navbar navbar-expand site-nav" data-bs-theme="dark">
      <div class="container">
        <a class="navbar-brand fw-bold" href="index.html">CleanSweep</a>
          <ul class="navbar-nav me-auto">
            <li class="nav-item"><a class="nav-link"  href="index.html">Home</a></li>
            <li class="nav-item"><a class="nav-link" href="dashboard.html">Dashboard</a></li>
            <li class="nav-item"><a class="nav-link active" aria-current="page" href="info.html">Info</a></li>
           
          </ul>
          <div class="d-flex gap-2">
            <a class="btn btn-primary" href="info.html">profile</a>
            <a class="btn btn-outline-primary" href="login.html">Logout</a>
          </div>
        </div>
      </div>
    </nav>
  </header>
  <main>
    <section>
      <div class="container">
        <h2>Cleaner Information</h2>
        <div>
          <label>Email:</label>
          <p id="newEmail">${cleaner.email()}</p>
          
        </div>
        <div>
          <label>First Name</label>
          <p>${cleaner.firstname()}</p>
        </div>
        <div>
          <label>Last Name</label>
          <p>${cleaner.lastname()}</p>
        </div>
        <div>
          <label>Business Name</label>
          <p>${cleaner.businessName()}</p>
        </div>
        <div>
          <label>Location</label>
          <p>${cleaner.location()}</p>
        </div>
        <div>
          <label>Hourly rate</label>
          <p>${cleaner.hourlyRate()}</p>
        </div>
        <div>
          <label>Specialties</label>
          <p>${cleaner.specialties()}</p>
        </div>
        <div>
          <label>Schedule</label>
          <p>${cleaner.schedule()}</p>
        </div>
         <button class="btn btn-primary-outline" onclick="editInfo()">edit</button>
      </div>
    </section>



      
  </main>
  


  

  </body> 

</html> 