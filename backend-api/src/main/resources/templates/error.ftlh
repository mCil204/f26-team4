<#import "/layout.ftlh" as l>
<@l.page title="Something went wrong">
<div class="container py-5 text-center">
        <h1 class="h3 fw-bold mb-4">Something went wrong</h1>
        <p>${errorMessage!"We're sorry, but something went wrong."}</p>
        <a class="btn btn-primary" href="/">Back to Home</a>
  </div>