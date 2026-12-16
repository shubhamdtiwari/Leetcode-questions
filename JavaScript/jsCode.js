'use strict';
/*
// Question 2620 :-  Counter

var createCounter = function (n) {
  return () => {
    console.log(n);
    return n++;
  };
};

const counter = createCounter(10);
counter(); // 10
counter(); // 11
counter(); // 12


///////////////////////////////////
// Other way

// var createCounter = function (n) {
//   let x = -1;
//   return function () {
//     x++;
//     return n + x;
//   };
// };

// const counter = createCounter(10);
// counter(); // 10
// counter(); // 11
// counter(); // 12


// Question :- 2667 Create Hello World Function

var createHelloWorld = () => {
  return (...args) => {
    console.log('Hello World');
  };
};

const f = createHelloWorld();
f(); // "Hello World"


// Question :- 2704 To Be Or Not To Be

var expect = function (val) {
  return {
    toBe: function (expected) {
      if (val === expected) {
        return true;
      } else {
        throw new Error('Not Equal');
      }
    },
    notToBe: function (unexpected) {
      if (val !== unexpected) {
        return true;
      } else {
        throw new Error('Equal');
      }
    },
  };
};

*/

// modified version of question 2704 To Be Or Not To Be

// const expect = (val) => {
//   return {
//     toBe: (expected) => {
//       if (val === expected) return true;
//       else throw new Error('Not Equal');
//     },
//     notTobe: (unexpected) => {
//       if (val !== unexpected) return true;
//       else throw new Error('Equal');
//     },
//   };
// };
/**
 * expect(5).toBe(5); // true
 * expect(5).notToBe(5); // throws "Equal"
 

var createCounter = function (init) {
  let count = init;
  return {
    increment: () => {
      return ++count;
    },
    decrement: () => {
      return --count;
    },
    reset: () => {
      count = init;
      return count;
    },
  };
};

const counter = createCounter(5);
console.log(counter.increment()); // 6
console.log(counter.reset()); // 5
console.log(counter.decrement()); // 4


// 2635. Apply Transform Over Each Element in Array

const arr = [1, 2, 3];
const fn = function plusone(n) {
  return n + 1;
};

var map = function (arr, fn) {
  const returnedArray = new Array(arr.length);
  for (let i = 0; i < arr.length; i++) {
    returnedArray[i] = fn(arr[i], i);
  }
  return returnedArray;
};

console.log(map(arr, fn));

// 2634. Filter Elements from Array

const arr = [0,10,20,30];
const fn = function greaterThan10(n) {
  return n > 10;
}

console.log(fn(arr[0]));

var filter = function (arr, fn) {
  const filtered = new Array();
  for (let i = 0; i < arr.length; i++) {
    if(fn(arr[i],i)){
      filtered.push(arr[i]);
    }
  }
  return filtered;
};
console.log(filter(arr, fn));


// 2626. Array Reduce Transformation

const nums = [1,2,3,4];
const fn = function sum(accm, curr){
  return accm + curr;
};

var reduce = function(arr, fn, init){
  if(arr.length === 0){
    return init;
  }
  
  for(let i = 0; i < arr.length; i++){
    init = fn(init, arr[i]);
  }
  return init;
}

console.log(reduce(nums, fn, 0));


//  2629. Function Composition


var compose = function(functions) {

  return function(x){
    for(let i = functions.length - 1; i <= 0; i--){
      x = functions[i](x);
    }
    return x;
  }
};

const fn = compose([x => x + 1, x => 2 * x])
// fn(4) // 9
console.log(fn(4));
*/
// 2703. Return Length of Arguments Passed

var argumentsLength = function(...args) {
    let counter = args.length;

    console.log(args);
    console.log(counter);
};


argumentsLength(1, 2, 3); // 3
