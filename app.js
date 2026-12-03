(() => {
      const icons = {
        overview: '<svg viewBox="0 0 24 24"><rect x="3" y="3" width="8" height="8" rx="2"></rect><rect x="14" y="3" width="7" height="5" rx="2"></rect><rect x="14" y="11" width="7" height="10" rx="2"></rect><rect x="3" y="14" width="8" height="7" rx="2"></rect></svg>',
        courses: '<svg viewBox="0 0 24 24"><path d="M4 5.5A2.5 2.5 0 0 1 6.5 3H20v16H6.5A2.5 2.5 0 0 0 4 21z"></path><path d="M4 5.5v13A2.5 2.5 0 0 1 6.5 16H20M8 7h8M8 10h6"></path></svg>',
        explore: '<svg viewBox="0 0 24 24"><circle cx="12" cy="12" r="9"></circle><path d="m15.6 8.4-2.1 5.1-5.1 2.1 2.1-5.1z"></path></svg>',
        calendar: '<svg viewBox="0 0 24 24"><rect x="3" y="5" width="18" height="16" rx="2"></rect><path d="M16 3v4M8 3v4M3 10h18M8 14h2M14 14h2M8 17h2"></path></svg>',
        teach: '<svg viewBox="0 0 24 24"><path d="m3 9 9-5 9 5-9 5z"></path><path d="M7 11.2V16c3.2 2.6 6.8 2.6 10 0v-4.8M21 9v6"></path></svg>',
        people: '<svg viewBox="0 0 24 24"><path d="M16 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path><circle cx="10" cy="7" r="4"></circle><path d="M20 21v-2a4 4 0 0 0-3-3.9M16 3.1a4 4 0 0 1 0 7.8"></path></svg>',
        clock: '<svg viewBox="0 0 24 24"><circle cx="12" cy="12" r="9"></circle><path d="M12 7v5l3 2"></path></svg>',
        play: '<svg viewBox="0 0 24 24"><path d="m9 6 10 6-10 6z"></path></svg>',
        plus: '<svg viewBox="0 0 24 24"><path d="M12 5v14M5 12h14"></path></svg>',
        cart: '<svg viewBox="0 0 24 24"><path d="M3 4h2l2.4 11.2a2 2 0 0 0 2 1.6h8.8a2 2 0 0 0 1.9-1.4L22 9H6"></path><circle cx="10" cy="21" r="1"></circle><circle cx="18" cy="21" r="1"></circle></svg>',
        lock: '<svg viewBox="0 0 24 24"><rect x="4" y="10" width="16" height="11" rx="2"></rect><path d="M8 10V7a4 4 0 0 1 8 0v3M12 14v3"></path></svg>',
        peopleSmall: '<svg viewBox="0 0 24 24"><path d="M16 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path><circle cx="10" cy="7" r="4"></circle><path d="M20 21v-2a4 4 0 0 0-3-3.9"></path></svg>'
      };
      const courses = [
        { id: 'ui-design', title: 'UI Design Essentials: From Wireframe to Prototype', teacher: 'Sarah Mitchell', initials: 'SM', category: 'Design', level: 'Beginner', emoji: '🎨', color: 'linear-gradient(135deg,#9b8cf0,#c6b8ff)', lessons: 24, hours: 8, rating: '4.9', price: 49, progress: 68, enrolled: true, note: 'Design your first polished interface with a clear, repeatable process.' },
        { id: 'react', title: 'Modern React & the Art of Building for the Web', teacher: 'Daniel Park', initials: 'DP', category: 'Development', level: 'Intermediate', emoji: '⚛️', color: 'linear-gradient(135deg,#68b9d2,#a8dcea)', lessons: 32, hours: 12, rating: '4.8', price: 79, progress: 32, enrolled: true, note: 'Build accessible, component-driven web experiences using React fundamentals.' },
        { id: 'productivity', title: 'The Creative Mind: Focus, Flow & Productivity', teacher: 'Amara Johnson', initials: 'AJ', category: 'Wellbeing', level: 'All levels', emoji: '🌱', color: 'linear-gradient(135deg,#72c7a6,#b5e5c4)', lessons: 18, hours: 5, rating: '4.9', price: 0, progress: 0, enrolled: true, note: 'A practical toolkit to protect your focus and make room for creative work.' },
        { id: 'data', title: 'Data Storytelling with Python & Pandas', teacher: 'Marcus Lee', initials: 'ML', category: 'Data', level: 'Intermediate', emoji: '📊', color: 'linear-gradient(135deg,#f2aa6c,#f7d49e)', lessons: 28, hours: 10, rating: '4.7', price: 59, progress: 0, enrolled: false, note: 'Turn real-world datasets into clear, compelling visual stories.' },
        { id: 'brand', title: 'Build a Brand People Remember', teacher: 'Nina Patel', initials: 'NP', category: 'Design', level: 'Beginner', emoji: '✳️', color: 'linear-gradient(135deg,#ed8797,#f3b1bc)', lessons: 20, hours: 7, rating: '4.8', price: 39, progress: 0, enrolled: false, note: 'Find your point of view and create a brand identity with intention.' },
        { id: 'typescript', title: 'TypeScript in Practice: Safer Apps, Better Teams', teacher: 'Theo Williams', initials: 'TW', category: 'Development', level: 'Intermediate', emoji: '⌘', color: 'linear-gradient(135deg,#6395dd,#9dc4ef)', lessons: 26, hours: 9, rating: '4.9', price: 69, progress: 0, enrolled: false, note: 'Bring confidence and clarity to everyday JavaScript projects.' },
        { id: 'web-programming', title: 'Full-Stack Web Programming: Build Modern Websites', teacher: 'Jordan Kim', initials: 'JK', category: 'Web Programming', level: 'Beginner', emoji: '🌐', color: 'linear-gradient(135deg,#405cda,#81a7fb)', lessons: 36, hours: 14, rating: '4.9', price: 69, progress: 0, enrolled: false, isNew: true, note: 'Create responsive websites, connect APIs and databases, and take a project from idea to deployment.' },
        { id: '3d-graphics', title: '3D Graphics & Animation with Blender', teacher: 'Riley Chen', initials: 'RC', category: '3D Graphics', level: 'Beginner', emoji: '🧊', color: 'linear-gradient(135deg,#7458cf,#cf92ef)', lessons: 28, hours: 11, rating: '4.8', price: 59, progress: 0, enrolled: false, isNew: true, note: 'Learn 3D modeling, materials, lighting, and animation by creating a polished scene.' },
        { id: 'android', title: 'Android App Development with Kotlin', teacher: 'Priya Nair', initials: 'PN', category: 'Android', level: 'Beginner', emoji: '📱', color: 'linear-gradient(135deg,#3b986c,#91d5ad)', lessons: 30, hours: 12, rating: '4.9', price: 79, progress: 0, enrolled: false, isNew: true, note: 'Build a practical Android app with Kotlin, modern layouts, navigation, and local data.' },
        { id: 'ai-learning', title: 'AI & Machine Learning: Learn by Building', teacher: 'Sam Rivera', initials: 'SR', category: 'AI & Machine Learning', level: 'Beginner', emoji: '🤖', color: 'linear-gradient(135deg,#1d355d,#59a5dd)', lessons: 32, hours: 13, rating: '4.9', price: 89, progress: 0, enrolled: false, isNew: true, note: 'Understand core AI and machine-learning ideas, explore responsible use, and build your first models.' },
        { id: 'python', title: 'Python Programming: From Basics to Real Projects', teacher: 'Avery Brooks', initials: 'AB', category: 'Python', level: 'Beginner', emoji: '🐍', color: 'linear-gradient(135deg,#d9a83b,#f2d98c)', lessons: 30, hours: 10, rating: '4.9', price: 59, progress: 0, enrolled: false, isNew: true, note: 'Learn Python fundamentals and use them to automate tasks and build useful projects.' },
        { id: 'csharp', title: 'C# & .NET: Build Your First Application', teacher: 'Noah Patel', initials: 'NP', category: 'C# & .NET', level: 'Beginner', emoji: '🔷', color: 'linear-gradient(135deg,#565fca,#9b8cff)', lessons: 34, hours: 13, rating: '4.8', price: 79, progress: 0, enrolled: false, isNew: true, note: 'Learn C# fundamentals and create a small application with the .NET platform.' }
      ];
      const state = {
        role: 'guest', page: 'explore', category: 'All courses', query: '',
        courses: courses, user: { student: null, teacher: null, admin: null }, enrolledIds: new Set(), progressByCourse: {},
        cartItems: [], cartSubtotalPaise: 0,
        adminPendingTeachers: [], adminPendingLoading: false, adminPendingError: '', approvingTeacherId: null,
        toastTimer: null
      };
      const pageContent = document.getElementById('page-content');
      const navigation = document.getElementById('navigation');
      let deferredInstallPrompt = null;

      function escapeHtml(value) {
        return String(value).replace(/[&<>"']/g, character => ({
          '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
        })[character]);
      }

      function formatPrice(price) {
        return price === 0 ? '<span class="price free">Free</span>' : '<span class="price">' + escapeHtml(new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 0 }).format(price)) + '</span>';
      }

      function courseCard(course, enrolledView) {
        const enrolled = enrolledView || state.enrolledIds.has(course.id);
        const inCart = state.cartItems.some(item => item.id === course.id);
        const action = enrolled ? 'lesson' : inCart ? 'view-cart' : 'add-to-cart';
        const progress = state.progressByCourse[course.id] || 0;
        const buttonText = enrolled ? (progress ? 'Continue learning' : 'Start learning') : inCart ? 'In your cart' : 'Add to cart';
        return '<article class="course-card">' +
          '<div class="course-cover" style="--cover:' + course.color + '">' +
            '<span class="course-category">' + escapeHtml(course.category) + '</span>' +
            (course.isNew ? '<span class="course-new">New</span>' : '') +
            '<span class="course-emoji" aria-hidden="true">' + escapeHtml(course.emoji) + '</span>' +
            '<span class="course-level">' + escapeHtml(course.level) + '</span>' +
          '</div>' +
          '<div class="course-info">' +
            '<h3>' + escapeHtml(course.title) + '</h3>' +
            '<div class="instructor"><span class="instructor-avatar">' + escapeHtml(course.initials) + '</span>' + escapeHtml(course.teacher) + '</div>' +
            '<div class="course-meta"><span>' + icons.play + ' ' + course.lessons + ' lessons</span><span>' + icons.clock + ' ' + course.hours + ' hrs</span><span class="rating">★ ' + escapeHtml(course.rating) + '</span></div>' +
            (enrolled && progress ? '<div class="progress-track"><div class="progress-fill" style="width:' + progress + '%"></div></div><div class="progress-label"><span>Course progress</span><span>' + progress + '%</span></div>' : '') +
            '<div class="course-footer">' + (enrolled ? '<span class="price free">In your library</span>' : formatPrice(course.price)) +
              '<button class="button small ' + (enrolled ? 'secondary' : '') + '" type="button" data-action="' + action + '" data-course="' + escapeHtml(course.id) + '">' + buttonText + '</button>' +
            '</div>' +
          '</div>' +
        '</article>';
      }

      function header(title, eyebrow, subtitle, action) {
        return '<div class="welcome-row"><div><div class="eyebrow">' + eyebrow + '</div><h1>' + title + '</h1><p class="subtitle">' + subtitle + '</p></div>' + (action || '') + '</div>';
      }

      function studentDashboard() {
        const enrolled = state.courses.filter(course => state.enrolledIds.has(course.id));
        const continuing = enrolled.filter(course => (state.progressByCourse[course.id] || 0) > 0);
        const firstName = escapeHtml(state.user.student.split(' ')[0] || 'Learner');
        return header('Good morning, ' + firstName + ' <span aria-hidden="true">☀️</span>', 'Student dashboard', 'A little progress each day adds up to big results.', '<button class="button" type="button" data-action="navigate" data-page="explore">' + icons.plus + ' Explore courses</button>') +
          '<section class="hero"><div class="hero-copy"><span class="hero-tag">✦ YOUR NEXT CHAPTER STARTS HERE</span><h2>Make room for what you want to become.</h2><p>Learn a new skill, find your creative flow, and turn curiosity into progress.</p><button class="button" type="button" data-action="navigate" data-page="explore">Find your next course <span aria-hidden="true">→</span></button></div><div class="hero-art" aria-hidden="true"><span class="art-spark one">✦</span><div class="art-card"><div class="art-top"><span>✦</span><span>✧</span></div><div class="play">' + icons.play + '</div><div class="art-lines"><i></i><i></i></div></div><span class="art-spark two">✧</span></div></section>' +
          '<div class="stats"><div class="stat-card"><div class="stat-icon purple">' + icons.courses + '</div><div><span class="stat-value">' + enrolled.length + '</span><span class="stat-label">Courses in progress</span></div></div><div class="stat-card"><div class="stat-icon blue">' + icons.clock + '</div><div><span class="stat-value">12.5 <small style="font-size:10px;font-weight:600">hrs</small></span><span class="stat-label">Learning time</span></div></div><div class="stat-card"><div class="stat-icon orange">' + icons.peopleSmall + '</div><div><span class="stat-value">5 <small style="font-size:10px;font-weight:600">days</small></span><span class="stat-label">Current learning streak</span></div></div></div>' +
          learningJourney() +
          '<section><div class="section-heading"><div><h2>Pick up where you left off</h2><p>Your learning journey, right where you paused.</p></div><button class="text-link" type="button" data-action="navigate" data-page="my-learning">My learning <span aria-hidden="true">→</span></button></div>' +
          (continuing.length ? '<div class="course-grid">' + continuing.slice(0, 3).map(course => courseCard(course, true)).join('') + '</div>' : '<div class="empty-state"><strong>Your next lesson is waiting.</strong>Browse courses and add one to your learning library.</div>') +
          '</section><section class="panel activity-panel"><div class="section-heading"><div><h2>Coming up for you</h2><p>Little reminders to keep your momentum.</p></div></div><div class="activity-list"><div class="activity-item"><div class="activity-icon">' + icons.play + '</div><div class="activity-copy"><strong>Finish your UI Design lesson</strong><span>Wireframes that work · Lesson 8</span></div><span class="activity-time">Today</span></div><div class="activity-item"><div class="activity-icon">' + icons.calendar + '</div><div class="activity-copy"><strong>Design feedback: live Q&amp;A</strong><span>With Sarah Mitchell</span></div><span class="activity-time">Thu, 4 PM</span></div><div class="activity-item"><div class="activity-icon">' + icons.courses + '</div><div class="activity-copy"><strong>Your weekly learning recap</strong><span>You showed up 4 days this week!</span></div><span class="activity-time">Fri</span></div></div></section>';
      }

      function learningJourney() {
        return '<div class="journey-grid"><section class="panel journey-panel"><div class="journey-heading"><div><div class="eyebrow">YOUR PROGRESS</div><h2>Learning journey</h2><p>See how your study time is adding up week by week.</p></div><span class="chart-period">Last 6 weeks</span></div>' +
          '<div class="journey-summary"><div><strong>4.1 <small>hrs</small></strong><span>logged this week</span></div><span class="chart-trend">↗ 2.9 hrs since week 1</span></div>' +
          '<div class="journey-chart"><svg viewBox="0 0 610 230" role="img" aria-labelledby="journey-chart-title journey-chart-description"><title id="journey-chart-title">Learning hours over the last six weeks</title><desc id="journey-chart-description">Weekly study hours: 1.2, 2.1, 1.8, 3.0, 2.7, and 4.1. This is sample dashboard data.</desc><defs><linearGradient id="journey-chart-fill" x1="0" x2="0" y1="0" y2="1"><stop offset="0%" stop-color="#5369e2" stop-opacity=".24"></stop><stop offset="100%" stop-color="#5369e2" stop-opacity="0"></stop></linearGradient></defs><g class="chart-grid"><line x1="58" y1="185" x2="584" y2="185"></line><line x1="58" y1="132" x2="584" y2="132"></line><line x1="58" y1="79" x2="584" y2="79"></line><line x1="58" y1="26" x2="584" y2="26"></line></g><g class="chart-axis"><text x="20" y="189">0h</text><text x="20" y="136">2h</text><text x="20" y="83">4h</text><text x="20" y="30">6h</text><text x="80" y="215">W1</text><text x="176" y="215">W2</text><text x="272" y="215">W3</text><text x="368" y="215">W4</text><text x="464" y="215">W5</text><text x="560" y="215">W6</text></g><path class="chart-area" d="M80 153 L176 129 L272 137 L368 105 L464 113 L560 76 L560 185 L80 185 Z"></path><path class="chart-line" d="M80 153 L176 129 L272 137 L368 105 L464 113 L560 76"></path><g class="chart-points"><circle cx="80" cy="153" r="4"><title>Week 1: 1.2 hours</title></circle><circle cx="176" cy="129" r="4"><title>Week 2: 2.1 hours</title></circle><circle cx="272" cy="137" r="4"><title>Week 3: 1.8 hours</title></circle><circle cx="368" cy="105" r="4"><title>Week 4: 3 hours</title></circle><circle cx="464" cy="113" r="4"><title>Week 5: 2.7 hours</title></circle><circle cx="560" cy="76" r="4"><title>Week 6: 4.1 hours</title></circle></g></svg></div><div class="chart-legend"><span><i></i>Hours learned</span><span class="sample-data">Sample activity</span></div></section>' +
          '<section class="panel goal-panel"><div class="section-heading"><div><div class="eyebrow">A STEADY RHYTHM</div><h2>Weekly goal</h2><p>Your personal learning target.</p></div></div><div class="goal-ring"><div><strong>4.1</strong><span>of 6 hours</span></div></div><p class="goal-message">You are 1.9 hours from this week’s goal. Keep going!</p></section></div>';
      }

      function courseCollection(list, title, description, emptyMessage) {
        if (!list.length) return '<div class="empty-state"><strong>' + emptyMessage + '</strong>Try a different search or category.</div>';
        const sectionId = state.page === 'explore' ? 'course-catalog' : 'my-courses';
        return '<div id="' + sectionId + '" class="section-heading"><div><h2>' + title + '</h2><p>' + description + '</p></div></div><div class="course-grid">' + list.map(course => courseCard(course, state.page === 'my-learning')).join('') + '</div>';
      }

      function formatInrPaise(paise) {
        return new Intl.NumberFormat('en-IN', {
          style: 'currency', currency: 'INR', minimumFractionDigits: 2, maximumFractionDigits: 2
        }).format(paise / 100);
      }

      function cartPage() {
        if (!state.cartItems.length) {
          return header('Your cart', 'Course cart', 'Your next skill is just around the corner.') +
            '<div class="empty-state"><strong>Your cart is ready for a course.</strong>Add a course from Explore, then return here to check out securely.<div class="modal-actions"><button class="button" type="button" data-action="navigate" data-page="explore">Explore courses</button></div></div>';
        }
        const rows = state.cartItems.map(item => '<article class="cart-row"><div class="cart-course-icon" style="--cover:' +
          (item.course ? item.course.color : 'linear-gradient(135deg,#405cda,#81a7fb)') + '">' +
          escapeHtml(item.course ? item.course.emoji : '📘') + '</div><div class="cart-course-copy"><strong>' +
          escapeHtml(item.title) + '</strong><span>' + escapeHtml(item.teacherName) + '</span></div><strong class="cart-price">' +
          formatInrPaise(item.pricePaise) + '</strong><button class="cart-remove" type="button" aria-label="Remove ' +
          escapeHtml(item.title) + ' from cart" data-action="remove-cart-item" data-course="' +
          escapeHtml(item.id) + '">Remove</button></article>').join('');
        return header('Your cart', 'Course cart', state.cartItems.length + ' course' +
          (state.cartItems.length === 1 ? '' : 's') + ' ready for secure checkout.') +
          '<div class="cart-layout"><section class="cart-items">' + rows +
          '</section><aside class="panel cart-summary"><div class="section-heading"><div><h2>Order summary</h2><p>Prices shown in Indian rupees.</p></div></div>' +
          '<div class="cart-subtotal"><span>Subtotal</span><strong>' + formatInrPaise(state.cartSubtotalPaise) +
          '</strong></div><p class="form-note">Your payment is processed securely by Razorpay. TechTeach never receives or stores your card details.</p>' +
          '<button class="button cart-checkout" type="button" data-action="start-checkout">' + icons.lock +
          ' Continue to secure checkout</button><button class="text-link cart-continue" type="button" data-action="navigate" data-page="explore">Continue exploring</button></aside></div>';
      }

      function marketplaceSpotlight(course) {
        return '<section class="marketplace-hero" aria-label="Featured course"><div class="marketplace-copy"><span class="marketplace-kicker">LEARN SKILLS FOR WHAT’S NEXT</span><h2>Turn your curiosity into your next big idea.</h2><p>Learn by building. Explore practical courses in web programming, AI, Android, 3D graphics, and more.</p><div class="marketplace-benefits"><span><i>✓</i> Learn at your pace</span><span><i>✓</i> Practice with projects</span><span><i>✓</i> Build useful skills</span></div><button class="button" type="button" data-action="browse-courses">Browse all courses <span aria-hidden="true">↓</span></button></div>' +
          '<article class="spotlight-course"><div class="spotlight-art" style="--cover:' + course.color + '"><span class="spotlight-tag">FEATURED PATH</span><span class="spotlight-emoji" aria-hidden="true">' + escapeHtml(course.emoji) + '</span><span class="spotlight-level">' + escapeHtml(course.level) + '</span></div><div class="spotlight-content"><span class="spotlight-eyebrow">A great place to start</span><h3>' + escapeHtml(course.title) + '</h3><div class="spotlight-meta"><span class="spotlight-rating">★ ' + escapeHtml(course.rating) + '</span><span>' + course.lessons + ' lessons</span><span>' + course.hours + ' hours</span></div><div class="spotlight-footer">' + formatPrice(course.price) + '<button class="button small" type="button" data-action="add-to-cart" data-course="' + escapeHtml(course.id) + '">Add to cart</button></div></div></article></section>';
      }

      function studentPage() {
        const query = state.query.trim().toLowerCase();
        const matching = state.courses.filter(course => {
          const matchesQuery = !query || (course.title + ' ' + course.teacher + ' ' + course.category).toLowerCase().includes(query);
          const matchesCategory = state.category === 'All courses' || course.category === state.category;
          return matchesQuery && matchesCategory;
        });
        if (state.page === 'dashboard') return studentDashboard();
        if (state.page === 'cart') return cartPage();
        if (state.page === 'my-learning') {
          const enrolled = matching.filter(course => state.enrolledIds.has(course.id));
          return header('Your learning library', 'My learning', 'All your courses, notes, and next steps in one place.') +
            courseCollection(enrolled, 'Your courses', enrolled.length + ' course' + (enrolled.length === 1 ? '' : 's') + ' in your library', 'Your library is ready for its first course.');
        }
        if (state.page === 'explore') {
          const categories = ['All courses', 'Web Programming', '3D Graphics', 'Android', 'AI & Machine Learning', 'Python', 'C# & .NET', 'Design', 'Development', 'Data', 'Wellbeing'];
          const featured = state.category === 'All courses' && !query ? state.courses.find(course => course.id === 'ai-learning') : null;
          const newFirst = matching.sort((a, b) => Number(Boolean(b.isNew)) - Number(Boolean(a.isNew)));
          return header('Find the next skill that opens doors.', 'Explore TechTeach', 'Hands-on courses for curious minds, ambitious ideas, and your next opportunity.', '<span class="catalog-count"><strong>' + matching.length + '</strong><span>courses to explore</span></span>') +
            (featured ? marketplaceSpotlight(featured) : '') +
            '<div class="filter-row">' + categories.map(category => '<button class="filter-chip ' + (state.category === category ? 'active' : '') + '" type="button" data-action="filter" data-category="' + category + '">' + category + '</button>').join('') + '</div>' +
            courseCollection(newFirst, 'Choose your next skill', matching.length + ' courses selected for your interests', 'No courses found.');
        }
        if (state.page === 'calendar') {
          return header('Your learning calendar', 'Schedule', 'A little structure makes space for a lot of growth.') +
            '<div class="panel"><div class="section-heading"><div><h2>This week</h2><p>May 19 — May 25</p></div></div><div class="activity-list"><div class="activity-item"><div class="activity-icon">' + icons.play + '</div><div class="activity-copy"><strong>Wireframes that work</strong><span>UI Design Essentials · Lesson 8</span></div><span class="activity-time">Today · 20 min</span></div><div class="activity-item"><div class="activity-icon">' + icons.calendar + '</div><div class="activity-copy"><strong>Design feedback: live Q&amp;A</strong><span>Hosted by Sarah Mitchell</span></div><span class="activity-time">Thu · 4:00 PM</span></div><div class="activity-item"><div class="activity-icon">' + icons.courses + '</div><div class="activity-copy"><strong>React state &amp; effects</strong><span>Modern React · Lesson 12</span></div><span class="activity-time">Fri · 25 min</span></div></div></div>';
        }
        return studentDashboard();
      }

      function teacherPage() {
        const mine = state.courses.filter(course => course.teacher === 'Alex Morgan');
        const rows = mine.length ? mine.map(course => '<div class="teacher-row"><div class="teacher-course-icon" style="--cover:' + course.color + '">' + escapeHtml(course.emoji) + '</div><div class="teacher-course-text"><strong>' + escapeHtml(course.title) + '</strong><span>' + course.lessons + ' lessons · ' + escapeHtml(course.category) + '</span></div><span class="teacher-course-state">Published</span><button class="button small secondary" type="button" data-action="lesson" data-course="' + escapeHtml(course.id) + '">Preview</button></div>').join('') : '<div class="empty-state"><strong>Your first course starts here.</strong>Create a course to begin building your teaching library.</div>';
        return header('Welcome to your teaching studio.', 'Teacher workspace', 'Create learning experiences, share your expertise, and grow your classroom.', '<button class="button" type="button" data-action="create-course">' + icons.plus + ' Create a course</button>') +
          '<div class="stats teacher-stats"><div class="stat-card"><div class="stat-icon purple">' + icons.courses + '</div><div><span class="stat-value">' + mine.length + '</span><span class="stat-label">Published courses</span></div></div><div class="stat-card"><div class="stat-icon blue">' + icons.peopleSmall + '</div><div><span class="stat-value">' + (mine.length * 38) + '</span><span class="stat-label">Students enrolled</span></div></div><div class="stat-card"><div class="stat-icon orange">' + icons.clock + '</div><div><span class="stat-value">2</span><span class="stat-label">Upcoming live sessions</span></div></div></div>' +
          '<section><div class="section-heading"><div><h2>Your courses</h2><p>Manage your published learning experiences.</p></div><button class="button secondary small" type="button" data-action="create-course">' + icons.plus + ' New course</button></div><div class="teacher-list">' + rows + '</div></section>' +
          '<section class="live-banner"><div><span class="live-indicator"><i></i> Live classroom</span><strong>Bring your next lesson to life.</strong><p>Schedule a session and invite students to join you.</p></div><button class="button small" type="button" data-action="host-live">Schedule a session</button></section>';
      }

      function adminPage() {
        let content;
        if (state.adminPendingLoading) {
          content = '<div class="empty-state" role="status">Loading pending teacher applications…</div>';
        } else if (state.adminPendingError) {
          content = '<div class="empty-state"><strong>Could not load applications.</strong>' + escapeHtml(state.adminPendingError) + '</div>';
        } else if (state.adminPendingTeachers.length) {
          content = '<div class="teacher-list">' + state.adminPendingTeachers.map(teacher =>
            '<article class="teacher-row"><div class="teacher-course-icon" style="--cover:linear-gradient(135deg,#405cda,#81a7fb)">' +
            escapeHtml(teacher.fullName.split(/\s+/).slice(0, 2).map(part => part.charAt(0)).join('').toUpperCase()) +
            '</div><div class="teacher-course-text"><strong>' + escapeHtml(teacher.fullName) +
            '</strong><span>' + escapeHtml(teacher.email) + ' · Pending approval</span></div>' +
            '<button class="button small" type="button" data-action="approve-teacher" data-teacher-id="' +
            escapeHtml(teacher.id) + '"' + (state.approvingTeacherId !== null ? ' disabled' : '') + '>' +
            (state.approvingTeacherId === String(teacher.id) ? 'Approving…' : 'Approve') + '</button></article>'
          ).join('') + '</div>';
        } else {
          content = '<div class="empty-state"><strong>No pending teacher applications.</strong>New applications will appear here.</div>';
        }
        return header('Teacher approvals', 'Administrator workspace', 'Review teacher applications before enabling their accounts.',
          '<button class="button secondary small" type="button" data-action="refresh-admin"' +
          (state.adminPendingLoading ? ' disabled' : '') + '>Refresh</button>') +
          '<section class="panel"><div class="section-heading"><div><h2>Pending applications</h2><p>' +
          state.adminPendingTeachers.length + ' waiting for review</p></div></div>' + content + '</section>';
      }

      function render() {
        const signedIn = state.role !== 'guest';
        const accountName = signedIn ? state.user[state.role] : 'Guest learner';
        document.getElementById('role-label').textContent = state.role === 'guest' ? 'Guest browsing' : state.role === 'student' ? 'Student account' : state.role === 'admin' ? 'Administrator account' : 'Teacher account';
        document.getElementById('user-name').textContent = accountName;
        document.getElementById('user-role').textContent = state.role === 'admin' ? 'Administrator account' : signedIn ? state.role + ' account' : 'Sign in to save your learning';
        document.getElementById('user-avatar').textContent = signedIn
          ? accountName.split(/\s+/).slice(0, 2).map(part => part.charAt(0)).join('').toUpperCase()
          : 'TT';
        document.getElementById('auth-action').hidden = signedIn;
        document.getElementById('logout-action').hidden = !signedIn;
        document.getElementById('cart-action').hidden = state.role === 'teacher' || state.role === 'admin';
        document.getElementById('cart-count').textContent = String(state.cartItems.length);
        const studentNav = [
          ['explore', 'Explore courses', icons.explore],
          ['dashboard', 'Dashboard', icons.overview],
          ['my-learning', 'My learning', icons.courses],
          ['cart', 'Cart', icons.cart],
          ['calendar', 'Schedule', icons.calendar]
        ];
        const teacherNav = [
          ['dashboard', 'Dashboard', icons.overview],
          ['my-learning', 'My courses', icons.courses],
          ['explore', 'Explore courses', icons.explore],
          ['calendar', 'Live sessions', icons.calendar]
        ];
        const guestNav = [
          ['explore', 'Explore courses', icons.explore],
          ['cart', 'Cart', icons.cart]
        ];
        const adminNav = [
          ['admin-approvals', 'Teacher approvals', icons.people]
        ];
        const links = state.role === 'student' ? studentNav : state.role === 'teacher' ? teacherNav : state.role === 'admin' ? adminNav : guestNav;
        navigation.innerHTML = links.map(([page, label, icon]) =>
          '<button class="nav-item ' + (state.page === page ? 'active' : '') + '" type="button" data-action="navigate" data-page="' + page + '"><span class="nav-icon">' + icon + '</span>' + label + (page === 'calendar' ? '<span class="nav-badge">2</span>' : '') + '</button>'
        ).join('') + (state.role === 'teacher' ? '<div class="workspace-label" style="margin-top:24px">Teaching</div><button class="nav-item" type="button" data-action="create-course"><span class="nav-icon">' + icons.teach + '</span>Course studio</button><button class="nav-item" type="button" data-action="host-live"><span class="nav-icon">' + icons.people + '</span>Host a session</button>' : '');
        const pageNames = { dashboard: 'Dashboard', 'my-learning': state.role === 'teacher' ? 'My courses' : 'My learning', explore: 'Explore courses', calendar: state.role === 'teacher' ? 'Live sessions' : 'Schedule', cart: 'Cart', 'admin-approvals': 'Teacher approvals' };
        document.getElementById('crumb').textContent = pageNames[state.page] || 'Dashboard';
        pageContent.innerHTML = state.role === 'admin'
          ? adminPage()
          : state.role === 'teacher' && state.page !== 'explore' && state.page !== 'cart'
            ? teacherPage()
            : studentPage();
      }

      function showToast(message) {
        const root = document.getElementById('toast-root');
        root.innerHTML = '<div class="toast" role="status">' + escapeHtml(message) + '</div>';
        window.clearTimeout(state.toastTimer);
        state.toastTimer = window.setTimeout(() => { root.innerHTML = ''; }, 3200);
      }

      const API_BASE = window.TECHTEACH_API_BASE || 'http://127.0.0.1:8080/api';
      const TOKEN_KEY = 'techteach-access-token';
      const GUEST_CART_KEY = 'techteach-guest-cart';
      let checkoutPending = false;
      const SOCIAL_CONFIG = window.TECHTEACH_SOCIAL_CONFIG || {};
      let googleLoginRole = 'student';
      let googleInitialized = false;
      let facebookSdkPromise = null;

      async function apiRequest(path, options) {
        const requestOptions = Object.assign({ method: 'GET', headers: {} }, options || {});
        const token = window.sessionStorage.getItem(TOKEN_KEY);
        if (token) requestOptions.headers.Authorization = 'Bearer ' + token;
        if (requestOptions.body && !requestOptions.headers['Content-Type']) {
          requestOptions.headers['Content-Type'] = 'application/json';
        }
        let response;
        try {
          response = await fetch(API_BASE + path, requestOptions);
        } catch (error) {
          throw new Error('Cannot reach the TechTeach server. Start the backend and try again.');
        }
        if (response.status === 204) return null;
        const contentType = response.headers.get('content-type') || '';
        const payload = contentType.includes('application/json') ? await response.json() : await response.text();
        if (!response.ok) {
          let message = '';
          if (payload && typeof payload === 'object') {
            message = payload.message || payload.detail || '';
          } else if (typeof payload === 'string') {
            message = payload.trim();
          }
          if (!message) message = 'The request could not be completed (HTTP ' + response.status + ').';
          if ((response.status === 401 || response.status === 403) && path.startsWith('/payments/')) {
            message = 'Your sign-in may have expired, or this account cannot purchase courses. Refresh the page and sign in as a student.';
          }
          const error = new Error(message);
          error.status = response.status;
          throw error;
        }
        return payload;
      }

      function guestCartItem(courseId) {
        const course = getCourse(courseId);
        if (!course) return null;
        return {
          id: course.id,
          title: course.title,
          teacherName: course.teacher,
          pricePaise: Math.round(course.price * 100),
          currency: 'INR',
          course: course
        };
      }

      function readGuestCart() {
        const stored = window.sessionStorage.getItem(GUEST_CART_KEY);
        if (!stored) return [];
        try {
          const ids = JSON.parse(stored);
          if (!Array.isArray(ids)) throw new Error('Saved cart is not a course list.');
          return Array.from(new Set(ids.filter(id => typeof id === 'string')))
            .map(guestCartItem).filter(Boolean);
        } catch (error) {
          console.error('Could not restore the guest cart.', error);
          window.sessionStorage.removeItem(GUEST_CART_KEY);
          showToast('Your saved guest cart could not be restored. Please add your courses again.');
          return [];
        }
      }

      function setCart(response) {
        state.cartItems = response.items.map(item => ({
          id: item.id,
          title: item.title,
          teacherName: item.teacherName,
          pricePaise: item.pricePaise,
          currency: item.currency || 'INR',
          course: getCourse(item.id)
        }));
        state.cartSubtotalPaise = response.subtotalPaise;
      }

      async function refreshCart() {
        if (state.role === 'student') {
          setCart(await apiRequest('/cart'));
          return;
        }
        state.cartItems = readGuestCart();
        state.cartSubtotalPaise = state.cartItems.reduce((sum, item) => sum + item.pricePaise, 0);
      }

      async function refreshEnrollments() {
        if (state.role !== 'student') return;
        const response = await apiRequest('/enrollments/my-courses');
        state.enrolledIds = new Set(response.map(course => course.id));
      }

      async function loadPendingTeachers() {
        state.adminPendingLoading = true;
        state.adminPendingError = '';
        render();
        try {
          state.adminPendingTeachers = await apiRequest('/admin/teachers/pending');
        } catch (error) {
          state.adminPendingError = error.message;
        } finally {
          state.adminPendingLoading = false;
          render();
        }
      }

      async function approveTeacher(teacherId) {
        if (state.approvingTeacherId !== null) return;
        state.approvingTeacherId = String(teacherId);
        render();
        try {
          const approved = await apiRequest('/admin/teachers/' + encodeURIComponent(teacherId) + '/approve', {
            method: 'POST'
          });
          state.adminPendingTeachers = state.adminPendingTeachers.filter(teacher => teacher.id !== approved.id);
          showToast(approved.fullName + ' approved as a teacher.');
        } catch (error) {
          showToast(error.message);
        } finally {
          state.approvingTeacherId = null;
          render();
        }
      }

      async function addCourseToCart(courseId) {
        if (state.enrolledIds.has(courseId)) {
          showToast('This course is already in your learning library.');
          return;
        }
        if (state.role === 'teacher') {
          showToast('Please sign out and use a student account to purchase courses.');
          return;
        }
        if (state.role === 'student') {
          setCart(await apiRequest('/cart/items', {
            method: 'POST',
            body: JSON.stringify({ courseId: courseId })
          }));
        } else {
          const item = guestCartItem(courseId);
          if (!item) throw new Error('That course is no longer available.');
          if (!state.cartItems.some(existing => existing.id === courseId)) {
            state.cartItems.push(item);
            state.cartSubtotalPaise += item.pricePaise;
            window.sessionStorage.setItem(GUEST_CART_KEY,
              JSON.stringify(state.cartItems.map(cartItem => cartItem.id)));
          }
        }
        render();
        showToast('Course added to your cart.');
      }

      async function removeCartItem(courseId) {
        if (state.role === 'student') {
          setCart(await apiRequest('/cart/items/' + encodeURIComponent(courseId), { method: 'DELETE' }));
        } else {
          state.cartItems = state.cartItems.filter(item => item.id !== courseId);
          state.cartSubtotalPaise = state.cartItems.reduce((sum, item) => sum + item.pricePaise, 0);
          window.sessionStorage.setItem(GUEST_CART_KEY,
            JSON.stringify(state.cartItems.map(cartItem => cartItem.id)));
        }
        render();
      }

      async function startCheckout() {
        if (state.role === 'guest') {
          openAuthForm('student', 'login');
          showToast('Sign in as a student to continue to checkout.');
          return;
        }
        if (state.role !== 'student') {
          showToast('Only student accounts can purchase courses.');
          return;
        }
        if (checkoutPending) return;
        checkoutPending = true;
        try {
          const order = await apiRequest('/payments/create-order', { method: 'POST' });
          if (order.amount === 0) {
            await Promise.all([refreshCart(), refreshEnrollments()]);
            state.page = 'my-learning';
            render();
            showToast('Free course added to your learning library.');
            checkoutPending = false;
            return;
          }
          if (!window.Razorpay) {
            throw new Error('Razorpay Checkout did not load. Check your internet connection and try again.');
          }
          const checkout = new window.Razorpay({
            key: order.keyId,
            amount: order.amount,
            currency: order.currency,
            name: order.name,
            description: order.description,
            order_id: order.orderId,
            prefill: { email: order.email },
            theme: { color: '#465bd2' },
            handler: async function (payment) {
              try {
                await apiRequest('/payments/verify', {
                  method: 'POST',
                  body: JSON.stringify({
                    razorpayOrderId: payment.razorpay_order_id,
                    razorpayPaymentId: payment.razorpay_payment_id,
                    razorpaySignature: payment.razorpay_signature
                  })
                });
                await Promise.all([refreshCart(), refreshEnrollments()]);
                state.page = 'my-learning';
                render();
                showToast('Payment verified. Your courses are ready in My learning.');
              } catch (error) {
                showToast(error.message);
              } finally {
                checkoutPending = false;
              }
            },
            modal: {
              ondismiss: function () {
                checkoutPending = false;
                showToast('Checkout closed. Your cart is unchanged.');
              }
            }
          });
          checkout.on('payment.failed', function (failure) {
            checkoutPending = false;
            showToast(failure.error && failure.error.description
              ? failure.error.description
              : 'Razorpay could not complete the payment. Your cart is unchanged.');
          });
          checkout.open();
        } catch (error) {
          checkoutPending = false;
          showToast(error.message);
        }
      }

      function openModal(title, subtitle, body) {
        document.getElementById('overlay-root').innerHTML =
          '<div class="modal-backdrop" data-action="backdrop"><section class="modal" role="dialog" aria-modal="true" aria-labelledby="modal-title"><header class="modal-head"><div><h2 id="modal-title">' + title + '</h2><p>' + subtitle + '</p></div><button class="close-button" type="button" aria-label="Close dialog" data-action="close">×</button></header><div class="modal-body">' + body + '</div></section></div>';
        const firstInput = document.querySelector('#overlay-root input, #overlay-root select, #overlay-root button');
        if (firstInput) firstInput.focus();
      }

      function closeModal() {
        document.getElementById('overlay-root').innerHTML = '';
      }

      function getCourse(id) {
        return state.courses.find(course => course.id === id);
      }

      function openAuthChoice() {
        openModal('Choose your TechTeach sign-in', 'Choose the sign-in for your TechTeach account.',
          '<div class="auth-choice-grid"><section class="auth-choice-card"><span class="eyebrow">FOR LEARNERS</span><h3>Student account</h3><p>Purchase courses, access your library, and track your learning.</p><div class="auth-choice-actions"><button class="button" type="button" data-action="auth-form" data-role="student" data-mode="login">Student sign in</button><button class="button secondary" type="button" data-action="auth-form" data-role="student" data-mode="register">Create student account</button></div></section><section class="auth-choice-card"><span class="eyebrow">FOR EDUCATORS</span><h3>Teacher account</h3><p>Sign in to your teaching workspace or request a teacher account.</p><div class="auth-choice-actions"><button class="button" type="button" data-action="auth-form" data-role="teacher" data-mode="login">Teacher sign in</button><button class="button secondary" type="button" data-action="auth-form" data-role="teacher" data-mode="register">Apply as a teacher</button></div><p class="form-note">New teacher accounts require administrator approval before access is enabled.</p></section><section class="auth-choice-card"><span class="eyebrow">RESTRICTED ACCESS</span><h3>Administrator</h3><p>Review and approve teacher applications.</p><div class="auth-choice-actions"><button class="button" type="button" data-action="auth-form" data-role="admin" data-mode="login">Admin sign in</button></div><p class="form-note">Administrator accounts are configured by the system operator.</p></section></div>');
      }

      function openAuthForm(role, mode) {
        const roleName = role === 'teacher' ? 'teacher' : role === 'admin' ? 'admin' : 'student';
        const registering = mode === 'register';
        const title = roleName === 'admin' ? 'Administrator sign in'
          : roleName === 'teacher' ? 'Teacher ' + (registering ? 'application' : 'sign in')
            : 'Student ' + (registering ? 'account' : 'sign in');
        const nameField = registering
          ? '<div class="field"><label for="auth-name">Full name</label><input id="auth-name" name="fullName" type="text" maxlength="100" autocomplete="name" required></div>'
          : '';
        const note = roleName === 'admin'
          ? '<p class="form-note">Administrator access is provisioned by the system operator. This form does not create administrator accounts.</p>'
          : roleName === 'teacher' && registering
            ? '<p class="form-note">Teacher applications are reviewed before your teaching workspace is activated.</p>'
            : '<p class="form-note">Your password is sent only to TechTeach for secure verification and is never stored in plain text.</p>';
        openModal(title, 'Secure ' + (roleName === 'admin' ? 'administrator' : roleName) + ' access to your TechTeach account.',
          '<form id="auth-form" class="form-grid" data-role="' + roleName + '" data-mode="' + (registering ? 'register' : 'login') + '">' +
          nameField + '<div class="field"><label for="auth-email">Email address</label><input id="auth-email" name="email" type="email" maxlength="150" autocomplete="email" required></div>' +
          '<div class="field"><label for="auth-password">Password</label><input id="auth-password" name="password" type="password" minlength="10" maxlength="72" autocomplete="' + (registering ? 'new-password' : 'current-password') + '" required></div>' +
          note + '<div class="modal-actions"><button class="button soft" type="button" data-action="auth-choice">Back</button><button class="button" type="submit">' +
          (registering ? (roleName === 'teacher' ? 'Submit application' : 'Create account') : 'Sign in') + '</button></div></form>');
      }

      function openAuthFormWithSocial(role, mode) {
        openAuthForm(role, mode);
        const button = document.createElement('button');
        button.className = 'button secondary';
        button.type = 'button';
        button.textContent = 'Continue with Google or Facebook';
        button.dataset.action = 'social-form';
        button.dataset.role = role === 'teacher' ? 'teacher' : 'student';
        const form = document.querySelector('#overlay-root .modal-body form');
        if (form) form.appendChild(button);
      }

      function openSocialForm(role) {
        const roleName = role === 'teacher' ? 'teacher' : 'student';
        const googleOption = SOCIAL_CONFIG.googleClientId
          ? '<div id="google-signin-button"></div>'
          : '<p class="form-note">Google sign-in is not configured. Add its client ID to the frontend configuration.</p>';
        const facebookOption = SOCIAL_CONFIG.facebookAppId
          ? '<button class="button secondary" type="button" data-action="facebook-signin" data-role="' + roleName + '">Continue with Facebook</button>'
          : '<p class="form-note">Facebook sign-in is not configured. Add its app ID to the frontend configuration.</p>';
        openModal('Continue with a social account', 'Create or access a TechTeach ' + roleName + ' account.',
          '<div class="form-grid">' + googleOption + facebookOption +
          (roleName === 'teacher' ? '<p class="form-note">New teacher accounts require administrator approval.</p>' : '') +
          '<div class="modal-actions"><button class="button soft" type="button" data-action="auth-choice">Back</button></div></div>');
        if (SOCIAL_CONFIG.googleClientId) prepareGoogleSignIn(roleName);
        if (SOCIAL_CONFIG.facebookAppId) ensureFacebookSdk().catch(error => showToast(error.message));
      }

      function loadExternalScript(id, source) {
        return new Promise((resolve, reject) => {
          let script = document.getElementById(id);
          if (script && script.dataset.loaded === 'true') {
            resolve();
            return;
          }
          if (!script) {
            script = document.createElement('script');
            script.id = id;
            script.src = source;
            script.async = true;
            script.onload = () => {
              script.dataset.loaded = 'true';
              resolve();
            };
            script.onerror = () => {
              script.remove();
              reject(new Error('Could not load the social sign-in provider.'));
            };
            document.head.appendChild(script);
            return;
          }
          script.addEventListener('load', () => {
            script.dataset.loaded = 'true';
            resolve();
          }, { once: true });
          script.addEventListener('error', () => {
            script.remove();
            reject(new Error('Could not load the social sign-in provider.'));
          }, { once: true });
        });
      }

      async function prepareGoogleSignIn(role) {
        try {
          await loadExternalScript('google-identity-script', 'https://accounts.google.com/gsi/client');
          googleLoginRole = role;
          if (!googleInitialized) {
            window.google.accounts.id.initialize({
              client_id: SOCIAL_CONFIG.googleClientId,
              callback: response => {
                if (!response.credential) {
                  showToast('Google did not return a sign-in credential.');
                  return;
                }
                submitSocialCredential(googleLoginRole, 'GOOGLE', response.credential);
              }
            });
            googleInitialized = true;
          }
          const button = document.getElementById('google-signin-button');
          if (button) {
            button.replaceChildren();
            window.google.accounts.id.renderButton(button, { theme: 'outline', size: 'large', text: 'continue_with', width: 280 });
          }
        } catch (error) {
          showToast(error.message);
        }
      }

      async function ensureFacebookSdk() {
        if (window.FB) return Promise.resolve();
        if (!facebookSdkPromise) {
          facebookSdkPromise = loadExternalScript('facebook-jssdk', 'https://connect.facebook.net/en_US/sdk.js')
            .then(() => {
              window.FB.init({ appId: SOCIAL_CONFIG.facebookAppId, xfbml: false, version: 'v23.0' });
            })
            .catch(error => {
              facebookSdkPromise = null;
              throw error;
            });
        }
        return facebookSdkPromise;
      }

      function facebookSignIn(role) {
        if (!window.FB) {
          showToast('Facebook sign-in is still loading. Please try again in a moment.');
          ensureFacebookSdk().catch(error => showToast(error.message));
          return;
        }
        window.FB.login(response => {
          const credential = response.authResponse && response.authResponse.accessToken;
          if (!credential) {
            showToast('Facebook sign-in was cancelled or denied.');
            return;
          }
          submitSocialCredential(role, 'FACEBOOK', credential);
        }, { scope: 'public_profile,email' });
      }

      async function submitSocialCredential(role, provider, credential) {
        const guestItems = state.role === 'guest' ? state.cartItems.slice() : [];
        try {
          const response = await apiRequest('/auth/social', {
            method: 'POST',
            body: JSON.stringify({ provider: provider, role: role.toUpperCase(), credential: credential })
          });
          await acceptAuthResponse(response, guestItems);
        } catch (error) {
          showToast(error.message);
        }
      }

      function openLesson(course) {
        openModal(escapeHtml(course.title), 'Your course workspace · ' + course.lessons + ' lessons · ' + course.hours + ' hours', '<div class="lesson-box"><div><span class="lesson-play">' + icons.play + '</span><strong>Lesson preview</strong><small>Connect a hosted video to play this lesson.</small></div></div><div class="lesson-note"><strong>Lesson notes</strong><p>' + escapeHtml(course.note) + '</p><p>Course notes, lesson resources, and downloadable files will appear here when connected to your learning content.</p></div><div class="modal-actions"><button class="button secondary" type="button" data-action="close">Back to learning</button><button class="button" type="button" data-action="mark-complete" data-course="' + escapeHtml(course.id) + '">Mark lesson complete</button></div>');
      }

      function openCreateCourse() {
        openModal('Create a course', 'Add the details for your next learning experience.', '<form id="course-form" class="form-grid"><div class="field"><label for="course-title">Course title</label><input id="course-title" name="title" type="text" maxlength="90" placeholder="e.g. The fundamentals of..." required></div><div class="field"><label for="course-category">Category</label><select id="course-category" name="category"><option>Design</option><option>Development</option><option>Data</option><option>Wellbeing</option></select></div><div class="field"><label for="course-description">What will students learn?</label><textarea id="course-description" name="description" maxlength="280" placeholder="Describe the course in a sentence..." required></textarea></div><div class="field"><label for="course-price">Price (INR)</label><input id="course-price" name="price" type="number" min="0" max="99999" step="1" value="0" required></div><div class="field"><label for="course-material">Course material <span style="font-weight:400;color:#9293a3">(optional in this preview)</span></label><input id="course-material" name="material" type="file" accept=".pdf,.mp4,.mov,.ppt,.pptx,.doc,.docx"></div><p class="form-note">Course authoring and media uploads are still preview-only and are not part of this checkout update.</p><div class="modal-actions"><button class="button soft" type="button" data-action="close">Cancel</button><button class="button" type="submit">Publish preview course</button></div></form>');
      }

      function openLiveSession() {
        openModal('Schedule a live session', 'Plan a lecture and let your learners know when to join.', '<form id="live-form" class="form-grid"><div class="field"><label for="session-title">Session title</label><input id="session-title" name="title" type="text" placeholder="e.g. Portfolio feedback and Q&amp;A" required></div><div class="field"><label for="session-date">Date and time</label><input id="session-date" name="date" type="datetime-local" required></div><p class="form-note">Preview only: no invitation or video meeting link will be created. Connect a live-streaming provider to host a real lecture.</p><div class="modal-actions"><button class="button soft" type="button" data-action="close">Cancel</button><button class="button" type="submit">Save session preview</button></div></form>');
      }

      function openInstallGuide() {
        const isAppleMobile = /iPad|iPhone|iPod/.test(navigator.userAgent) || (navigator.platform === 'MacIntel' && navigator.maxTouchPoints > 1);
        const instructions = isAppleMobile
          ? 'Open the Share menu in Safari, then choose “Add to Home Screen”.'
          : 'Open your browser menu and choose “Install TechTeach” or “Add to Home screen”.';
        openModal('Install TechTeach', 'Take your learning space with you.', '<p class="form-note">' + instructions + ' The installed app opens in its own window and keeps the course interface available offline after your first visit.</p><div class="modal-actions"><button class="button" type="button" data-action="close">Got it</button></div>');
      }

      async function installApp() {
        if (!deferredInstallPrompt) {
          openInstallGuide();
          return;
        }
        const promptEvent = deferredInstallPrompt;
        deferredInstallPrompt = null;
        try {
          await promptEvent.prompt();
          const choice = await promptEvent.userChoice;
          showToast(choice.outcome === 'accepted' ? 'TechTeach is ready to use as an app.' : 'Install cancelled. You can install TechTeach later.');
        } catch (error) {
          console.error('Could not open the TechTeach install prompt.', error);
          showToast('The install prompt could not be opened. Use your browser menu to install TechTeach.');
        }
      }

      function navigate(page) {
        if (page === 'cart' && state.role === 'teacher') {
          showToast('The course cart is available to student accounts.');
          return;
        }
        if (state.role === 'admin' && page !== 'admin-approvals') return;
        state.page = page;
        if (page === 'explore') state.category = 'All courses';
        document.getElementById('sidebar').classList.remove('open');
        render();
        window.scrollTo({ top: 0, behavior: 'smooth' });
      }

      async function mergeGuestCart(guestItems) {
        for (const item of guestItems.filter(cartItem => !state.enrolledIds.has(cartItem.id))) {
          await apiRequest('/cart/items', {
            method: 'POST',
            body: JSON.stringify({ courseId: item.id })
          });
        }
        window.sessionStorage.removeItem(GUEST_CART_KEY);
      }

      async function submitAuthForm(formElement) {
        const formData = new FormData(formElement);
        const role = formElement.dataset.role;
        const mode = formElement.dataset.mode;
        const request = {
          email: String(formData.get('email')).trim(),
          password: String(formData.get('password'))
        };
        if (mode === 'register') request.fullName = String(formData.get('fullName')).trim();
        const guestItems = state.role === 'guest' ? state.cartItems.slice() : [];
        try {
          const response = await apiRequest('/auth/' + role + '/' + mode, {
            method: 'POST',
            body: JSON.stringify(request)
          });
          await acceptAuthResponse(response, guestItems);
        } catch (error) {
          showToast(error.message);
        }
      }

      async function acceptAuthResponse(response, guestItems) {
        if (!response.token) {
          closeModal();
          showToast(response.message || 'Your account request was received.');
          return;
        }
        window.sessionStorage.setItem(TOKEN_KEY, response.token);
        state.role = response.user.role.toLowerCase();
        state.user[state.role] = response.user.fullName;
        state.page = state.role === 'student' ? 'explore' : state.role === 'admin' ? 'admin-approvals' : 'dashboard';
        state.query = '';
        document.getElementById('search-input').value = '';
        closeModal();
        let refreshProblem = '';
        if (state.role === 'student') {
          try {
            await refreshEnrollments();
            await mergeGuestCart(guestItems);
            await refreshCart();
          } catch (error) {
            refreshProblem = 'Signed in, but your cart or library could not be refreshed: ' + error.message;
          }
        } else if (state.role === 'admin') {
          await loadPendingTeachers();
        } else {
          state.cartItems = [];
          state.cartSubtotalPaise = 0;
        }
        render();
        showToast(refreshProblem || ('Welcome, ' + state.user[state.role] + '.'));
      }

      async function restoreSession() {
        const token = window.sessionStorage.getItem(TOKEN_KEY);
        if (!token) {
          await refreshCart();
          render();
          return;
        }
        try {
          const profile = await apiRequest('/auth/me');
          state.role = profile.role.toLowerCase();
          state.user[state.role] = profile.fullName;
          state.page = state.role === 'admin' ? 'admin-approvals' : state.role === 'teacher' ? 'dashboard' : 'explore';
          if (state.role === 'student') {
            await Promise.all([refreshCart(), refreshEnrollments()]);
          } else if (state.role === 'admin') {
            await loadPendingTeachers();
          }
        } catch (error) {
          if (error.status === 401 || error.status === 403) {
            window.sessionStorage.removeItem(TOKEN_KEY);
          }
          state.role = 'guest';
          state.user = { student: null, teacher: null, admin: null };
          state.cartItems = readGuestCart();
          state.cartSubtotalPaise = state.cartItems.reduce((sum, item) => sum + item.pricePaise, 0);
          showToast(error.status
            ? 'Your saved sign-in could not be restored. Please sign in again.'
            : error.message);
        }
        render();
      }

      document.addEventListener('click', event => {
        const target = event.target.closest('[data-action]');
        if (!target) return;
        const action = target.dataset.action;
        if (action === 'backdrop' && event.target !== target) return;
        if (action === 'navigate') { event.preventDefault(); navigate(target.dataset.page || 'dashboard'); }
        else if (action === 'filter') { state.category = target.dataset.category; render(); }
        else if (action === 'auth-choice') openAuthChoice();
        else if (action === 'auth-form') {
          if (target.dataset.role === 'admin') openAuthForm('admin', 'login');
          else openAuthFormWithSocial(target.dataset.role, target.dataset.mode);
        }
        else if (action === 'social-form') openSocialForm(target.dataset.role);
        else if (action === 'facebook-signin') facebookSignIn(target.dataset.role);
        else if (action === 'logout') {
          window.sessionStorage.removeItem(TOKEN_KEY);
          state.role = 'guest';
          state.user = { student: null, teacher: null, admin: null };
          state.adminPendingTeachers = [];
          state.adminPendingError = '';
          state.approvingTeacherId = null;
          state.enrolledIds = new Set();
          state.cartItems = [];
          state.cartSubtotalPaise = 0;
          state.page = 'explore';
          render();
          showToast('You have signed out.');
        }
        else if (action === 'view-cart') navigate('cart');
        else if (action === 'add-to-cart') addCourseToCart(target.dataset.course).catch(error => showToast(error.message));
        else if (action === 'remove-cart-item') removeCartItem(target.dataset.course).catch(error => showToast(error.message));
        else if (action === 'start-checkout') startCheckout();
        else if (action === 'refresh-admin') loadPendingTeachers();
        else if (action === 'approve-teacher') approveTeacher(target.dataset.teacherId);
        else if (action === 'browse-courses') {
          const catalog = document.getElementById('course-catalog');
          if (catalog) catalog.scrollIntoView({ behavior: 'smooth', block: 'start' });
        }
        else if (action === 'menu') document.getElementById('sidebar').classList.toggle('open');
        else if (action === 'signin') openAuthChoice();
        else if (action === 'close' || action === 'backdrop') closeModal();
        else if (action === 'lesson') { const course = getCourse(target.dataset.course); if (course) openLesson(course); }
        else if (action === 'mark-complete') {
          const course = getCourse(target.dataset.course);
          if (course && state.enrolledIds.has(course.id)) {
            state.progressByCourse[course.id] = Math.min(100, (state.progressByCourse[course.id] || 0) + 10);
          }
          closeModal();
          render();
          showToast('Lesson marked complete. Nice work!');
        }
        else if (action === 'create-course') openCreateCourse();
        else if (action === 'host-live') openLiveSession();
        else if (action === 'install-app') installApp();
        else if (action === 'notifications') showToast('You’re all caught up on notifications.');
        else if (action === 'help') showToast('Help center preview — connect your support page to enable help resources.');
      });

      document.addEventListener('submit', async event => {
        event.preventDefault();
        if (event.target.id === 'auth-form') {
          await submitAuthForm(event.target);
        } else if (event.target.id === 'course-form') {
          const form = new FormData(event.target);
          const title = String(form.get('title')).trim();
          const description = String(form.get('description')).trim();
          const price = Number(form.get('price'));
          if (!title || !description || !Number.isFinite(price) || price < 0 || price > 999) {
            showToast('Please check the course details and enter a price from $0 to $999.');
            return;
          }
          const category = String(form.get('category'));
          const coverByCategory = {
            Design: ['🖌️', 'linear-gradient(135deg,#9b8cf0,#c6b8ff)'],
            Development: ['💻', 'linear-gradient(135deg,#68b9d2,#a8dcea)'],
            Data: ['📈', 'linear-gradient(135deg,#f2aa6c,#f7d49e)'],
            Wellbeing: ['🌿', 'linear-gradient(135deg,#72c7a6,#b5e5c4)']
          };
          const cover = coverByCategory[category];
          const id = 'teacher-' + Date.now().toString(36);
          state.courses.unshift({ id, title, teacher: state.user.teacher, initials: 'AM', category, level: 'All levels', emoji: cover[0], color: cover[1], lessons: 1, hours: 1, rating: 'New', price, progress: 0, enrolled: false, note: description });
          closeModal();
          state.page = 'dashboard';
          render();
          restoreSession();
          showToast('Course preview published. Add lessons and content when your backend is connected.');
        } else if (event.target.id === 'live-form') {
          closeModal();
          showToast('Live session saved in the preview. Connect a video provider to host it.');
        }
      });

      document.getElementById('search-input').addEventListener('input', event => {
        state.query = event.target.value;
        if (state.query && state.page !== 'explore' && state.page !== 'my-learning') state.page = 'explore';
        render();
        const search = document.getElementById('search-input');
        search.focus();
        search.setSelectionRange(search.value.length, search.value.length);
      });

      document.addEventListener('keydown', event => {
        if (event.key === 'Escape') {
          closeModal();
          document.getElementById('sidebar').classList.remove('open');
        }
      });

      const installButton = document.querySelector('[data-action="install-app"]');
      const isStandalone = window.matchMedia('(display-mode: standalone)').matches || navigator.standalone === true;
      if (isStandalone) {
        installButton.hidden = true;
      }
      window.addEventListener('beforeinstallprompt', event => {
        event.preventDefault();
        deferredInstallPrompt = event;
      });
      window.addEventListener('appinstalled', () => {
        deferredInstallPrompt = null;
        installButton.hidden = true;
        showToast('TechTeach has been installed.');
      });

      render();

      if ('serviceWorker' in navigator && location.protocol !== 'file:') {
        window.addEventListener('load', () => {
          navigator.serviceWorker.register('./service-worker.js').catch(error => {
            console.error('TechTeach offline support could not be enabled.', error);
          });
        });
      }
    })();