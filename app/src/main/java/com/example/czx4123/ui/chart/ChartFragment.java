package com.example.czx4123.ui.chart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.czx4123.R;
import com.example.czx4123.bean.BoomMenuItemBean;
import com.example.czx4123.databinding.FragmentChartBinding;
import com.example.czx4123.utils.AuthGuard;
import com.nightonke.boommenu.BoomButtons.TextInsideCircleButton;
import com.nightonke.boommenu.BoomMenuButton;

public class ChartFragment extends Fragment {

    private FragmentChartBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        ChartViewModel chartViewModel =
                new ViewModelProvider(this).get(ChartViewModel.class);

        binding = FragmentChartBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        BoomMenuButton bmb = (BoomMenuButton) root.findViewById(R.id.bmb);
        chartViewModel.getBoomMenuItemList().observe(getViewLifecycleOwner(),boomMenuItemBeans -> {
            for (BoomMenuItemBean boomMenuItemBean : boomMenuItemBeans) {
                TextInsideCircleButton.Builder builder = new TextInsideCircleButton.Builder();
                builder.normalText(boomMenuItemBean.getTitle())
                                .normalImageRes(boomMenuItemBean.getImageId())
                                        .listener(index->{

                                            AuthGuard.check(getContext(),Navigation.findNavController(getView()),()->{
                                                switch (index){
                                                    case 0:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_lineFragment);
                                                        break;
                                                    case 1:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_barFragment);
                                                        break;
                                                    case 2:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_pieFragment);
                                                        break;
                                                    case 3:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_combinedFragment);
                                                        break;
                                                    case 4:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_horizontalBarFragment);
                                                        break;

                                                    case 5:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_candleFragment);
                                                        break;

                                                    case 6:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_bubbleFragment);
                                                        break;
                                                    case 7:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_areaFragment);
                                                        break;
                                                    case 8:
                                                        Navigation.findNavController(root).navigate(R.id.action_navigation_chart_to_scatterFragment);
                                                        break;
                                                }

                                            });

                                        });
                bmb.addBuilder(builder);
            }
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}