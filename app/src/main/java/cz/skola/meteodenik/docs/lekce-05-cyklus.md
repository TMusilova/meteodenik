# Lekce 05 – tabulka životního cyklu

| Scénář | Můj předpoklad | Skutečnost z Logcatu | Proč se to liší |
|---|---|---|---|
| 1. Start aplikace z ikony |  | 2026-11-05 17:47:10.646 10723-10723 Cyklus                  cz.skola.meteodenik                  D  MainActivity  onCreate   (savedInstanceState = null)
MainActivity  onStart
MainActivity  onResume |  |
| 2. Rotace displeje |  | MainActivity  onPause
MainActivity  onStop
MainActivity  onDestroy
MainActivity  onCreate   (savedInstanceState = Bundle[{android:viewHierarchyState=Bundle[{android:views={16908290=android.view.AbsSavedState$1@f78f817}}], androidx.lifecycle.BundlableSavedStateRegistry.key=Bundle[{androidx.lifecycle.internal.SavedStateHandlesProvider=Bundle[{}], SaveableStateRegistry:-1=Bundle[{}]}], android:lastAutofillId=1073741824, android:fragments=android.app.FragmentManagerState@ae2d404}])
MainActivity  onStart
MainActivity  onResume |  |
| 3. Stisk Home |  | MainActivity  onPause
MainActivity  onStop |  |
| 4. Návrat do aplikace |  | MainActivity  onRestart
MainActivity  onStart
MainActivity  onResume |  |
| 5. Stisk Zpět na MainActivity |  | MainActivity  onPause
MainActivity  onStop |  |
| 6. adb shell am kill na pozadí + návrat |  | ---------------------------- PROCESS ENDED (9749) for package cz.skola.meteodenik ----------------------------
---------------------------- PROCESS STARTED (9840) for package cz.skola.meteodenik ----------------------------
MainActivity  onCreate   (savedInstanceState = Bundle[{android:viewHierarchyState=Bundle[mParcelledData.dataSize=128], androidx.lifecycle.BundlableSavedStateRegistry.key=Bundle[{androidx.lifecycle.internal.SavedStateHandlesProvider=Bundle[EMPTY_PARCEL], SaveableStateRegistry:-1=Bundle[EMPTY_PARCEL]}], android:lastAutofillId=1073741824, android:fragments=android.app.FragmentManagerState@bff1362}])
MainActivity  onStart
MainActivity  onResume |  |