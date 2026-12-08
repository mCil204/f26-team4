<#import "layout.ftlh" as l>
<#assign specialtyLabels = {
  "petFriendly": "Pet-friendly",
  "ecoFriendly": "Eco-friendly",
  "deepCleaning": "Deep cleaning",
  "commercialSpaces": "Commercial spaces"
}>
<@l.page title="My Cleaner Profile" active="profile">
<section class="py-5 bg-body-tertiary">
  <div class="container">
    <div class="mx-auto" style="max-width: 800px;">
      <div class="card-body p-4 p-md-5">
        <h1 class="h3 fw-bold mb-0">${cleaner.businessName!''}</h1>
        <p class="text-body-secondary mb-0">${cleaner.firstName} ${cleaner.lastName}</p>
        <hr>
        <dl class="row gy-3 my-4">
          <dt class="col-sm-3">Email</dt>
          <dd class="col-sm-9 mb-0">${cleaner.email}</dd>

          <dt class="col-sm-3">Phone</dt>
          <dd class="col-sm-9 mb-0">${cleaner.phone!'Not provided'}</dd>

          <dt class="col-sm-3">Address</dt>
          <dd class="col-sm-9 mb-0">
            ${cleaner.streetAddress!''}<br>
            ${cleaner.city!''}<#if cleaner.state?has_content>, ${cleaner.state}</#if> ${cleaner.zipCode!''}
          </dd>

          <dt class="col-sm-3">Hourly rate</dt>
          <dd class="col-sm-9 mb-0">&#36;${cleaner.hourlyRate}/hr</dd>

          <dt class="col-sm-3">Specialty</dt>
          <dd class="col-sm-9 mb-0">
            <#if cleaner.specialties??>${specialtyLabels[cleaner.specialties?string]!cleaner.specialties?string}<#else>Not set</#if>
          </dd>

          <dt class="col-sm-3">Available on</dt>
          <dd class="col-sm-9 mb-0"><#if cleaner.availability??>${cleaner.availability?string}<#else>Not set</#if></dd>

          <dt class="col-sm-3">About</dt>
          <dd class="col-sm-9 mb-0">${cleaner.businessDescription!'No description yet.'}</dd>
        </dl>
        <a class="btn btn-outline-dark" href="/cleaner/profile/edit">Edit Profile</a>
      </div>
    </div>
  </div>
</section>
</@l.page>     