<#import "layout.ftlh" as l>
<@l.page title="My Appointments" active="appointments">
<section class="py-5 bg-body-tertiary">
  <div class="container" style="max-width: 900px;">
    <h1 class="display-6 fw-bold mb-4">My Appointments</h1>

    <h2 class="h4 fw-bold mb-3">Upcoming</h2>
    <div class="vstack gap-3 mb-5">
      <#list upcoming as a>
        <article class="card">
          <div class="p-4 d-md-flex justify-content-between align-items-start gap-3">
            <div>
              <h3 class="h5 fw-bold">${a.cleaner.businessName!''}</h3>
              <p class="mb-1">${a.appointmentDate} &middot; ${a.startTime} - ${a.endTime}</p>
              <p class="mb-1">Service: ${a.serviceType!''}</p>
              <p class="mb-0 text-body-secondary">Notes: ${a.notes!'None'}</p>
            </div>
            <form method="post" action="/appointments/${a.appointmentId?c}/cancel"
                  onsubmit="return confirm('Cancel this appointment?');">
              <button type="submit" class="btn btn-outline-danger">Cancel</button>
            </form>
          </div>
        </article>
      <#else>
        <div class="card">
          <div class="p-4">No upcoming appointments. <a href="/browse">Browse cleaners</a> to book one.</div>
        </div>
      </#list>
    </div>

    <h2 class="h4 fw-bold mb-3">Past</h2>
    <div class="vstack gap-3">
      <#list past as a>
        <article class="card">
          <div class="p-4">
            <div class="d-flex justify-content-between align-items-start">
              <h3 class="h5 fw-bold">${a.cleaner.businessName!''}</h3>
              <span class="badge ${(a.status == 'CANCELLED')?then('text-bg-secondary', 'text-bg-success')}">
                ${(a.status == 'CANCELLED')?then('Cancelled', 'Completed')}
              </span>
            </div>
            <p class="mb-1">${a.appointmentDate} &middot; ${a.startTime} - ${a.endTime}</p>
            <p class="mb-1">Service: ${a.serviceType!''}</p>
            <p class="mb-0 text-body-secondary">Notes: ${a.notes!'None'}</p>
          </div>
        </article>
      <#else>
        <div class="card"><div class="p-4">No past appointments yet.</div></div>
      </#list>
    </div>
  </div>
</section>
</@l.page>