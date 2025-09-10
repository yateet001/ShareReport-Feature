import { configureStore, createSlice } from '@reduxjs/toolkit';
import type { PayloadAction } from '@reduxjs/toolkit';


// Example slice (you can replace this with your real data later)
const appSlice = createSlice({
  name: 'app',
  initialState: {
    user: null as string | null
  },
  reducers: {
    setUser: (state, action: PayloadAction<string | null>) => {
      state.user = action.payload;
    }
  }
});

export const { setUser } = appSlice.actions;

// Create store
export const store = configureStore({
  reducer: {
    app: appSlice.reducer
  }
});

// Type helpers for use in components
export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;
