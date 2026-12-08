<#import "layout.ftlh" as l>
<#assign serviceTypes = ["Standard cleaning", "Deep cleaning", "Move in/out", "Office cleaning"]>
<#macro fieldError name>
    <#if errors[name]??>
        <div class="text-danger small mt-1">${errors[name]}</div>
    </#if>
</#macro>

<@l.page title="Book a Cleaner" active="browse">
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-md-10 col-lg-6">
      <div class="card p-4 p-md-5">
        <h1 class="h3 fw-bold mb-2">Book ${cleaner.businessName!''}</h1>
        <p class="text-body-secondary mb-4">
          ${cleaner.city!''}<#if cleaner.state?has_content>, ${cleaner.state}</#if>
          &middot; &#36;${cleaner.hourlyRate}/hr
        </p>

        <form method="post" action="/cleaners/${cleaner.cleanerId?c}/book">
          <div class="mb-3">
            <label for="appointmentDate" class="form-label">Date</label>
            <input type="date" class="form-control" id="appointmentDate" name="appointmentDate"
                   min="${.now?string('yyyy-MM-dd')}" value="${form.appointmentDate!}">
            <@fieldError "appointmentDate"/>
          </div>

          <div class="row g-3 mb-3">
            <div class="col-md-6">
              <label for="startTime" class="form-label">Start time</label>
              <input type="time" class="form-control" id="startTime" name="startTime" value="${form.startTime!}">
              <@fieldError "startTime"/>
            </div>
            <div class="col-md-6">
              <label for="endTime" class="form-label">End time</label>
              <input type="time" class="form-control" id="endTime" name="endTime" value="${form.endTime!}">
              <@fieldError "endTime"/>
            </div>
          </div>

          <div class="mb-3">
            <label for="serviceType" class="form-label">Service type</label>
            <select class="form-select" id="serviceType" name="serviceType">
              <option value="">Choose one</option>
              <#list serviceTypes as s>
                <option value="${s}" <#if (form.serviceType!'') == s>selected</#if>>${s}</option>
              </#list>
            </select>
            <@fieldError "serviceType"/>
          </div>

          <div class="mb-4">
            <label for="notes" class="form-label">Notes for the cleaner</label>
            <textarea class="form-control" id="notes" name="notes" rows="3"
                      placeholder="Pets, parking, areas to focus on...">${form.notes!}</textarea>
            <@fieldError "notes"/>
          </div>

          <button type="submit" class="btn btn-primary btn-lg w-100">Book Appointment</button>
        </form>
        <a href="/browse" class="d-block text-center mt-3">Back to browse</a>
      </div>
    </div>
  </div>
</div>
</@l.page>