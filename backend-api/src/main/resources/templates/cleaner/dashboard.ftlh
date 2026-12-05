<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Dashboard | CleanSweep</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="../style.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" defer></script>
</head>

<body class="d-flex flex-column min-vh-100">

  </head>
<body class="d-flex flex-column min-vh-100">
    <header>
    <nav class="navbar navbar-expand site-nav" data-bs-theme="dark">
      <div class="container">
        <a class="navbar-brand fw-bold" href="../index.html">CleanSweep</a>
          <ul class="navbar-nav me-auto">
            <li class="nav-item"><a class="nav-link"  href="../index.html">Home</a></li>
            <li class="nav-item"><a class="nav-link active" aria-current="page" href="dashboard.html">Dashboard</a></li>
            <li class="nav-item"><a class="nav-link" href="info.html">Info</a></li>
          </ul>
          <div class="d-flex gap-2">
            <a class="btn btn-primary" href="info.html">profile</a>
            <a class="btn btn-outline-primary" href="login.html">Logout</a>
          </div>
        </div>
      </div>
    </nav>
  </header>

  <main class="flex-grow-1">
    <section>
        <div class="container" ="py-5">
            <h1> welcome ${cleaner.firstname()}</h1>
        </div>
      <div class="container py-5">
        <h1 class="display-6 fw-bold mb-4">Dashboard</h1>
        <div class="row g-4">
          <div class="col-md-6 col-lg-4">
            <div class="card service-card p-4 p-md-5 text-center">
              <h2 class="h5 fw-bold mb-4">appointments</h2>
              <a class="btn btn-primary" href="bookings.html">Go to Bookings</a> 
            </div>
          </div>
         
      </div>
    </section>


  
  <footer class="site-footer py-5">
    <p class="mb-0 small text-center">
      &copy; 2026 CleanSweep. All rights reserved. For Educational Purposes Only.
    </p>
  </footer>

</body>

</html>