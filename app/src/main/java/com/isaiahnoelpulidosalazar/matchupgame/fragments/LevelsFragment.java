package com.isaiahnoelpulidosalazar.matchupgame.fragments;

import static android.content.Context.MODE_PRIVATE;
import static com.isaiahnoelpulidosalazar.matchupgame.MainActivity.startFragment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import androidx.transition.Slide;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;
import com.isaiahnoelpulidosalazar.matchupgame.GameActivity;
import com.isaiahnoelpulidosalazar.matchupgame.R;

public class LevelsFragment extends Fragment {

    TextView[] lvls;
    SharedPreferences preferences;

    public LevelsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_levels, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView back = view.findViewById(R.id.back);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startFragment.setEnterTransition(new Slide(Gravity.START).setStartDelay(250));
                requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.main, startFragment).commit();
            }
        });

        TextView lvl1 = view.findViewById(R.id.lvl1);
        TextView lvl2 = view.findViewById(R.id.lvl2);
        TextView lvl3 = view.findViewById(R.id.lvl3);
        TextView lvl4 = view.findViewById(R.id.lvl4);
        TextView lvl5 = view.findViewById(R.id.lvl5);
        TextView lvl6 = view.findViewById(R.id.lvl6);
        TextView lvl7 = view.findViewById(R.id.lvl7);
        TextView lvl8 = view.findViewById(R.id.lvl8);
        TextView lvl9 = view.findViewById(R.id.lvl9);

        lvls = new TextView[]{lvl1, lvl2, lvl3, lvl4, lvl5, lvl6, lvl7, lvl8, lvl9};

        preferences = requireActivity().getSharedPreferences("match_up_game.preferences", MODE_PRIVATE);
    }

    @Override
    public void onResume() {
        super.onResume();

        for (int a = 0; a < lvls.length; a++){
            int a_final = a;
            if (preferences.getInt("level", 0) >= a + 1){
                lvls[a].setText(String.valueOf(a + 1));
            }
            lvls[a].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (lvls[a_final].getText().equals("?")){
                        Snackbar.make(v, "Finish the previous level to play this level.", Snackbar.LENGTH_SHORT).show();
                    } else {
                        Intent intent = new Intent(requireContext(), GameActivity.class);
                        intent.putExtra("level", a_final + 1);
                        startActivity(intent);
                    }
                }
            });
        }
    }
}