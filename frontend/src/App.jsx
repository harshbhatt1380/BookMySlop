
import './App.css'

const movies = [
  {
    id: 1,
    title: 'The Dark Knight',
    genre: 'Action · Crime',
    rating: '9.0',
    emoji: '🦇',
    theme: 'batman',
  },
  {
    id: 2,
    title: 'Interstellar',
    genre: 'Sci-Fi · Adventure',
    rating: '8.7',
    emoji: '🚀',
    theme: 'space',
  },
  {
    id: 3,
    title: 'Inception',
    genre: 'Sci-Fi · Thriller',
    rating: '8.8',
    emoji: '🌀',
    theme: 'dream',
  },
  {
    id: 4,
    title: 'Dune: Part Two',
    genre: 'Sci-Fi · Adventure',
    rating: '8.5',
    emoji: '🏜️',
    theme: 'dune',
  },
]

function Navbar() {
  return (
    <nav className="navbar">
      <a className="brand" href="#">
        <span className="brand-icon">M</span>
        CineBook
      </a>

      <div className="nav-links">
        <a href="#movies">Movies</a>
        <a href="#about">About</a>
      </div>

      <button className="login-button">Sign in</button>
    </nav>
  )
}

function MovieCard({ movie }) {
  return (
    <article className="movie-card">
      <div className={`movie-poster ${movie.theme}`}>
        <span className="poster-emoji">{movie.emoji}</span>
        <span className="rating">★ {movie.rating}</span>
      </div>

      <div className="movie-info">
        <h3>{movie.title}</h3>
        <p>{movie.genre}</p>
        <button className="book-button">
          Book tickets
        </button>
      </div>
    </article>
  )
}

function App() {
  return (
    <div className="app">
      <Navbar />

      <main>
        <section className="hero">
          <p className="eyebrow">YOUR NEXT MOVIE NIGHT STARTS HERE</p>
          <h1>
            Great movies.
            <br />
            <span>Unforgettable nights.</span>
          </h1>
          <p className="hero-description">
            Discover movies, explore showtimes, and reserve
            your favourite seats.
          </p>
          <a className="explore-button" href="#movies">
            Explore movies <span>→</span>
          </a>
        </section>

        <section className="movies-section" id="movies">
          <div className="section-heading">
            <div>
              <p className="eyebrow">NOW SHOWING</p>
              <h2>Find your next favourite</h2>
            </div>
            <span className="movie-count">
              {movies.length} movies
            </span>
          </div>

          <div className="movie-grid">
            {movies.map((movie) => (
              <MovieCard key={movie.id} movie={movie} />
            ))}
          </div>
        </section>
      </main>

      <footer id="about">
        <span className="brand">CineBook</span>
        <p>Made for people who love movies.</p>
      </footer>
    </div>
  )
}

export default App
