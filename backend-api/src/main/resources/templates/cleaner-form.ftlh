<#import "layout.ftlh" as l>
<#assign specialtyLabels = {
  "petFriendly": "Pet-friendly",
  "ecoFriendly": "Eco-friendly",
  "deepCleaning": "Deep cleaning",
  "commercialSpaces": "Commercial spaces"
}>
<#assign days = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"]>
<#assign selSpec = (form.specialties??)?then(form.specialties?string, '')>
<#assign selDay = (form.availability??)?then(form.availability?string, '')>
<#macro fieldError name>
    <#if errors[name]??>
        <div class="text-danger small mt-1">${errors[name]}</div>
    </#if>
</#macro>

<@l.page title=formTitle active="profile">
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-md-10 col-lg-7">
      <div class="card p-4 p-md-5">
        <h1 class="h3 fw-bold mb-4">${formTitle}</h1>

        <form method="post" action="${formAction}">
          <div class="mb-3">
            <label for="businessName" class="form-label">Business name</label>
            <input type="text" class="form-control" id="businessName" name="businessName" value="${form.businessName!}">
            <@fieldError "businessName"/>
          </div>

          <div class="mb-3">
            <label for="businessDescription" class="form-label">About your business</label>
            <textarea class="form-control" id="businessDescription" name="businessDescription" rows="3">${form.businessDescription!}</textarea>
          </div>

          <div class="row g-3 mb-3">
            <div class="col-md-6">
              <label for="firstName" class="form-label">First name</label>
              <input type="text" class="form-control" id="firstName" name="firstName" value="${form.firstName!}">
              <@fieldError "firstName"/>
            </div>
            <div class="col-md-6">
              <label for="lastName" class="form-label">Last name</label>
              <input type="text" class="form-control" id="lastName" name="lastName" value="${form.lastName!}">
              <@fieldError "lastName"/>
            </div>
          </div>

          <div class="row g-3 mb-3">
            <div class="col-md-7">
              <label for="email" class="form-label">Email address</label>
              <input type="email" class="form-control" id="email" name="email" value="${form.email!}">
              <@fieldError "email"/>
            </div>
            <div class="col-md-5">
              <label for="phone" class="form-label">Phone number</label>
              <input type="tel" class="form-control" id="phone" name="phone" value="${form.phone!}">
            </div>
          </div>

          <div class="mb-3">
            <label for="streetAddress" class="form-label">Street address</label>
            <input type="text" class="form-control" id="streetAddress" name="streetAddress" value="${form.streetAddress!}">
            <@fieldError "streetAddress"/>
          </div>

          <div class="row g-3 mb-3">
            <div class="col-md-5">
              <label for="city" class="form-label">City</label>
              <input type="text" class="form-control" id="city" name="city" value="${form.city!}">
              <@fieldError "city"/>
            </div>
            <div class="col-md-3">
              <label for="state" class="form-label">State</label>
              <input type="text" class="form-control" id="state" name="state" value="${form.state!}">
              <@fieldError "state"/>
            </div>
            <div class="col-md-4">
              <label for="zipCode" class="form-label">Zip code</label>
              <input type="text" class="form-control" id="zipCode" name="zipCode" value="${form.zipCode!}">
              <@fieldError "zipCode"/>
            </div>
          </div>

          <div class="row g-3 mb-3">
            <div class="col-md-4">
              <label for="hourlyRate" class="form-label">Hourly rate ($)</label>
              <input type="number" class="form-control" id="hourlyRate" name="hourlyRate" min="0" step="0.01"
                     value="<#if form.hourlyRate??>${form.hourlyRate?c}</#if>">
              <@fieldError "hourlyRate"/>
            </div>
            <div class="col-md-4">
              <label for="specialties" class="form-label">Specialty</label>
              <select class="form-select" id="specialties" name="specialties">
                <option value="">Choose one</option>
                <#list specialtyLabels?keys as k>
                  <option value="${k}" <#if selSpec == k>selected</#if>>${specialtyLabels[k]}</option>
                </#list>
              </select>
              <@fieldError "specialties"/>
            </div>
            <div class="col-md-4">
              <label for="availability" class="form-label">Available on</label>
              <select class="form-select" id="availability" name="availability">
                <option value="">Choose a day</option>
                <#list days as d>
                  <option value="${d}" <#if selDay == d>selected</#if>>${d}</option>
                </#list>
              </select>
              <@fieldError "availability"/>
            </div>
          </div>

          <div class="mb-3">
            <label for="password" class="form-label"><#if isEdit>New password<#else>Create password</#if></label>
            <input type="password" class="form-control" id="password" name="password">
            <#if isEdit><div class="form-text">Leave blank to keep your current password.</div></#if>
            <@fieldError "password"/>
          </div>

          <div class="mb-4">
            <label for="confirmPassword" class="form-label">Confirm password</label>
            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword">
            <@fieldError "confirmPassword"/>
          </div>

          <button type="submit" class="btn btn-primary btn-lg w-100"><#if isEdit>Save Changes<#else>Create Profile</#if></button>
        </form>

        <#if isEdit>
          <a href="/cleaner/profile" class="d-block text-center mt-3">Cancel</a>
        <#else>
          <p class="mt-4 mb-0 text-center text-body-secondary">
            Already have an account? <a href="/login">Log in here.</a>
          </p>
        </#if>
      </div>
    </div>
  </div>
</div>
</@l.page>