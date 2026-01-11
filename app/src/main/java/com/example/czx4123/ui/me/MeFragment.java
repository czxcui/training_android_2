package com.example.czx4123.ui.me;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.czx4123.R;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.czx4123.bean.User;
import com.example.czx4123.databinding.FragmentMeBinding;
import com.example.czx4123.utils.AuthGuard;

import cn.bmob.v3.BmobUser;
import de.hdodenhof.circleimageview.CircleImageView;


public class MeFragment extends Fragment {

    private FragmentMeBinding binding;
    private boolean isLogin;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {


        binding = FragmentMeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        CircleImageView circleImageView=root.findViewById(R.id.circleImageView);
        circleImageView.setOnClickListener(this::click);

        TextView textView=root.findViewById(R.id.textView);
        textView.setOnClickListener(this::click);
        if (BmobUser.isLogin()) {
            User user = BmobUser.getCurrentUser(User.class);
            textView.setText(user.getNickName());
            isLogin=true;
        } else {
            textView.setText("点击登录");
            isLogin=false;
        }
        LinearLayout mapLine=root.findViewById(R.id.map);
        mapLine.setOnClickListener(v -> {
            AuthGuard.check(getContext(),Navigation.findNavController(getView()),()->{
                Navigation.findNavController(v).navigate(R.id.action_navigation_me_to_mapFragment);
            });

        });

        //添加日历点击事件
        LinearLayout calendarLine=root.findViewById(R.id.ll_calendar);
        calendarLine.setOnClickListener(v->{
            AuthGuard.check(getContext(),Navigation.findNavController(getView()),()->{
            Navigation.findNavController(v).navigate(R.id.action_navigation_me_to_calendarFragment);
            });
        });

        //添加星座点击事件
        LinearLayout constellation=root.findViewById(R.id.ll_constellation);
        constellation.setOnClickListener(v->{
            AuthGuard.check(getContext(),Navigation.findNavController(getView()),()->{
                Navigation.findNavController(v).navigate(R.id.action_navigation_me_to_constellationFragment);
            });
        });

        return root;
    }

    private void click(View view) {
        if(isLogin){
            Navigation.findNavController(view).navigate(R.id.action_navigation_me_to_infoFragment);
        }else{
            Navigation.findNavController(view).navigate(R.id.action_navigation_me_to_loginFragment);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}