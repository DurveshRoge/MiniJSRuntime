// TC-6: Advanced Array Methods (map, filter, reduce)
const nums = [1, 2, 3, 4, 5, 6];
const doubled = nums.map(n => n * 2);
const even = doubled.filter(n => n % 4 === 0);
const sum = even.reduce((acc, curr) => acc + curr, 0);

console.log("Map result: " + doubled.join(","));
console.log("Filter result: " + even.join(","));
console.log("Reduce sum: " + sum);

// TC-7: Date Handling
const now = new Date();
const year = now.getFullYear();
console.log("Is Year valid: " + (year >= 2026));

// TC-8: Array Operations (push, pop, shift, splice)
let stack = [10, 20];
stack.push(30);
stack.pop();
stack.shift();
stack.splice(0, 0, 5); // Insert 5 at index 0
console.log("Final Stack: " + stack.join(","));

// TC-9: Arrow Functions & Closures
const multiplier = (factor) => (num) => num * factor;
const triple = multiplier(3);
console.log("Arrow function result: " + triple(10));

// TC-10: String Operations
let text = "  MiniJS Runtime  ";
console.log("Trimmed: '" + text.trim() + "'");
console.log("Includes 'Runtime': " + text.includes("Runtime"));
console.log("Replace: " + text.replace("MiniJS", "MegaJS").trim());