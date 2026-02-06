/*        Gallery    */
const imagesPerPage = 9;
let currentPage = 1;

const allImages = [
  // Replace these with your actual image URLs or paths
  "img/gallery1.jpg","img/gallery6.jpg","img/gallery11.jpg","img/gallery16.jpg",
  "img/gallery2.jpg","img/gallery7.jpg","img/gallery12.jpg","img/gallery17.jpg",
  "img/gallery3.jpg","img/gallery8.jpg","img/gallery13.jpg","img/gallery18.jpg",
  "img/gallery4.jpg","img/gallery9.jpg","img/gallery14.jpg","img/gallery19.jpg",
  "img/gallery5.jpg","img/gallery10.jpg","img/gallery15.jpg","img/gallery20.jpg",
  "img/gallery21.jpg","img/gallery22.jpg","img/gallery23.jpg","img/gallery24.jpg",
  "img/gallery25.jpg","img/gallery26.jpg","img/gallery27.jpg", "img/gallery28.jpg",
  "img/gallery29.jpg","img/gallery30.jpg","img/gallery31.jpg","img/gallery32.jpg"
];

function displayImages() {
  const grid = document.getElementById('imageGrid');
  grid.innerHTML = "";

  const start = (currentPage - 1) * imagesPerPage;
  const end = start + imagesPerPage;
  const imagesToShow = allImages.slice(start, end);

  imagesToShow.forEach(src => {
    const img = document.createElement('img');
    img.src = src;
    grid.appendChild(img);
  });
}

function goToPage(page) {
  currentPage = page;
  updateActiveButton();
  displayImages();
}

function prevPage() {
  if (currentPage > 1) {
    currentPage--;
    updateActiveButton();
    displayImages();
  }
}

function nextPage() {
  if (currentPage < Math.ceil(allImages.length / imagesPerPage)) {
    currentPage++;
    updateActiveButton();
    displayImages();
  }
}

function updateActiveButton() {
  document.querySelectorAll('.pagination button').forEach(btn => btn.classList.remove('active'));
  document.querySelectorAll('.pagination button')[currentPage].classList.add('active');
}

displayImages();
updateActiveButton();


