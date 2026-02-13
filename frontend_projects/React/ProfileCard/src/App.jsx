import React from 'react'
import { BrowserRouter, Route, Routes } from 'react-router-dom';
import Index from './pages/Index.jsx';
import Error from './pages/Error.jsx';
import Page1 from './pages/Page1.jsx';
import Page2 from './pages/Page2.jsx';

const App = () => {

  return (
    <BrowserRouter>
      <Routes>
        
        <Route path="/" element={<Index />} />
        <Route path="/page1" element={<Page1 />} />
        <Route path="/page2" element={<Page2 />} />
        <Route path="*" element={<Error />} />

      </Routes>
    </BrowserRouter>
  );

};

export default App;