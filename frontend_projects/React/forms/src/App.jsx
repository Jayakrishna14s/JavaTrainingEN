import React from "react";

const App = () => {
  const courses = ["telugu", "hindi", "english", "maths"];
  const mcqs = [
    {
      id:1,
      question: "Choose anyone",
      options: ["A", "B", "C", "D"],
    },
    {
      id:2,
      question: "Choose anyone",
      options: ["A", "B", "C", "D"],
    },
  ];
  return (
    <div className="box-border h-screen w-screen bg-gray-200 flex items-start justify-center overflow-scroll p-10">
      <form className="px-32 py-16 rounded border-black border-2 bg-white flex flex-col justify-center items-center gap-5 ">
        <label className="flex flex-col">
          <span>Username</span>
          <input
            className="bg-gray-100 rounded border-gray-400 border-1 p-2"
            name="username"
            placeholder="Enter username"
            value=""
            onChange=""
          />
        </label>

        <label className="flex flex-col">
          <span>Password</span>
          <input
            className="bg-gray-100 rounded border-gray-400 border-1 p-2"
            name="password"
            placeholder="Enter Password"
            value=""
            onChange=""
          />
        </label>

        <label className="flex flex-col w-full">
          <span>Select the Courses</span>
          {courses.map((course) => (
            <label className="flex items-left  w-full gap-2">
              <input
                className="bg-gray-100 rounded border-gray-400 border-1 p-2"
                type="checkbox"
                placeholder="Enter Password"
                key={course}
                value={false}
                onChange=""
              />

              <span>{course}</span>
            </label>
          ))}
        </label>

        <label className="flex flex-col w-full">
          <span>Choose the correct answer</span>
          {mcqs.map((mcq) => (
            <label className="flex items-start flex-col w-full gap-2">
              <span>{mcq.question}</span>
              {mcq.options.map((option) => (
                <label className="flex gap-4">
                <input
                  className="bg-gray-100 rounded border-gray-400 border-1 p-2"
                  type="radio"
                  key={`question-${mcq.id}`}
                  name={`question-${mcq.id}`}
                  value={option}
                  onChange=""
                  // checked={false}
                />
                <span>{option}</span>

                </label>
              ))}
            </label>
          ))}
        </label>

        <label className="flex  w-full gap-2">
          <input
            className="bg-gray-100 rounded border-gray-400 border-1 p-2"
            type="checkbox"
            name="acceptTerms"
            checked=""
            onChange=""
          />

          <span>Accept the terms</span>
        </label>

        <button
          onClick=""
          disabled={false}
          className="p-2 bg-blue-500 border-2 border-black w-full rounded my-4 disabled:bg-gray-300"
        >
          Print the data collected!!
        </button>
      </form>
    </div>
  );
};

export default App;
