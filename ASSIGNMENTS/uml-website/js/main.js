// UML Guide — Main JS
// Highlight active sidebar links on scroll

document.addEventListener('DOMContentLoaded', () => {
  // Active nav link
  const links = document.querySelectorAll('.nav-link');
  const path = window.location.pathname.split('/').pop();
  links.forEach(l => {
    if (l.getAttribute('href') === path || l.getAttribute('href') === './' + path) {
      l.classList.add('active');
    }
  });

  // Scroll-spy for sidebar
  const sections = document.querySelectorAll('.content-section[id]');
  const sideLinks = document.querySelectorAll('.sidebar-nav a');

  if (sections.length && sideLinks.length) {
    const observer = new IntersectionObserver((entries) => {
      entries.forEach(e => {
        if (e.isIntersecting) {
          sideLinks.forEach(l => l.classList.remove('active'));
          const match = document.querySelector(`.sidebar-nav a[href="#${e.target.id}"]`);
          if (match) match.classList.add('active');
        }
      });
    }, { rootMargin: '-20% 0px -70% 0px' });

    sections.forEach(s => observer.observe(s));
  }

  // Smooth scrolling for hash links
  document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function(e) {
      const target = document.querySelector(this.getAttribute('href'));
      if (target) {
        e.preventDefault();
        target.scrollIntoView({ behavior: 'smooth', block: 'start' });
      }
    });
  });
});
