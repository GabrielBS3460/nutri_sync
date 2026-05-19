/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{vue,js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        'gym-red': '#C93924',
        'gym-dark': '#040303',
        'gym-card': '#111111',
      }
    },
  },
  plugins: [],
}
