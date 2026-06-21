import type { Config } from "tailwindcss";

export default {
  content: ["./index.html", "./src/**/*.{ts,tsx}"],
  theme: {
    extend: {
      colors: {
        gold: {
          DEFAULT: "#D4AF37",
          dark: "#B8860B",
        },
        gain: "#16a34a",
        loss: "#dc2626",
      },
    },
  },
  plugins: [],
} satisfies Config;
