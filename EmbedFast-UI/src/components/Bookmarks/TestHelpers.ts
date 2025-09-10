test.skip('no-op to avoid suite error', () => {
  // no-op: intentionally empty
});
export {};
// export const initialState = {
//   data: {
//     userDetails: {
//       userId: 'a500a0ba-c8de-42c8-9601-570001021d54',
//       tenants: [
//         {
//           tenantId: 'f6e4dc1e-9a6e-415b-b611-baac55afcc1b',
//           tenantName: 'string',
//         },
//       ],
//     },
//   },
// };

// // Bookmark Api call implementation for success case.
// export const loadBookmark = jest.fn(_action => {
//   return Promise.resolve({
//     type: 'loadBookmarkAPI/fulfilled',
//     payload: [
//       {
//         reportId: '04cc006f-65cc-44c2-9104-a2c14994e9e8',
//         modifiedByUserId: 'a500a0ba-c8de-42c8-9601-570001021d54',
//         bookmarkState:
//           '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',
//         displayName: 1234,
//         reportBookmarkId: 'b0c5a27a-75a7-4550-9c83-58211e7eb4df',
//         type: 'personal',
//       },
//       {
//         bookmarkState:
//           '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',
//         displayName: '13213123',
//         modifiedByUserId: 'a500a0ba-c8de-42c8-9601-570001021d54',
//         reportBookmarkId: '5c8bacf4-abdb-4b92-bee5-128380bcff72',
//         reportId: '04cc006f-65cc-44c2-9104-a2c14994e9e8',
//         type: 'personal',
//       },
//     ],
//   });
// });

// export const deleteBookmark = jest.fn(_action =>
//   Promise.resolve({
//     payload: { statusCode: 200 },
//   }),
// );

// export const addBookmark = jest.fn(_action =>
//   Promise.resolve({
//     payload: {
//       bookmarkState:
//         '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',
//       displayName: '123',
//       type: 'personal',
//     },
//   }),
// );

// export const updateBookmark = jest.fn(_action =>
//   Promise.resolve({
//     payload: {
//       bookmarkState:
//         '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',
//       displayName: '123',
//       type: 'personal',
//     },
//   }),
// );
// // Bookmark Api call implementation for Failed case.

// export const deleteBookmarkFail = jest.fn(_action => {
//   return Promise.reject();
// });

// export const addBookmarkFail = jest.fn(_action => {
//   return Promise.reject();
// });

// export const updateBookmarkFail = jest.fn(_action => {
//   return Promise.reject();
// });

// //Bookmark api call implementation for worng payload
// export const loadBookmarkWrongData = jest.fn(_action => {
//   return Promise.resolve({
//     type: 'Fail',
//     payload: [{ errorMessage: 'Wrong payload' }],
//   });
// });

// export const deleteBookmarkWrongData = jest.fn(_action => {
//   return Promise.resolve({
//     type: 'Fail',
//     payload: [{ errorMessage: 'Wrong payload', statusCode: '' }],
//   });
// });

// export const addBookmarkWrongData = jest.fn(_action => {
//   return Promise.resolve({
//     type: 'Fail',
//     payload: [{ errorMessage: 'Wrong payload', hasOwnProperty: '' }],
//   });
// });

// export const updateBookmarkWrongData = jest.fn(_action => {
//   return Promise.resolve({
//     type: 'Fail',
//     payload: [{ errorMessage: 'Wrong payload', hasOwnProperty: '' }],
//   });
// });
