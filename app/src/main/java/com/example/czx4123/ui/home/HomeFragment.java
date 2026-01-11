package com.example.czx4123.ui.home;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.czx4123.R;
import com.example.czx4123.adapter.HomeAdapter;
import com.example.czx4123.adapter.ImageAdapter;
import com.example.czx4123.adapter.ImageTitleNumAdapter;
import com.example.czx4123.bean.NewsBean;
import com.example.czx4123.databinding.FragmentHomeBinding;
import com.example.czx4123.utils.AuthGuard;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.youth.banner.Banner;
import com.youth.banner.adapter.BannerAdapter;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.transformer.ZoomOutPageTransformer;

import java.util.Arrays;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HomeViewModel homeViewModel ;
    private HomeAdapter homeAdapter ;
    private Banner<?, BannerAdapter<?,?>> banner;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        homeViewModel=new ViewModelProvider(this).get(HomeViewModel.class);
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        RefreshLayout refreshLayout = (RefreshLayout) root.findViewById(R.id.refreshLayout);

        RecyclerView recyclerView=root.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        homeAdapter=new HomeAdapter(null);
        recyclerView.setAdapter(homeAdapter);
        //空视图
        homeAdapter.setEmptyView(R.layout.empty_home);
        //头视图
        View headerView=inflater.inflate(R.layout.header_home,container,false);
        homeAdapter.addHeaderView(headerView);
        homeAdapter.setHeaderWithEmptyEnable(true);

        banner = headerView.findViewById(R.id.banner);
        banner.addBannerLifecycleObserver(this)//添加生命周期观察者
                .setPageTransformer(new ZoomOutPageTransformer())
                .setIndicator(new CircleIndicator(getContext()))
                .start();

        banner.setAdapter(new ImageAdapter(Arrays.asList(R.drawable.pic_item_list_default,
                R.drawable.pic_item_list_default,R.drawable.pic_item_list_default)));

        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshlayout) {
                refreshlayout.finishRefresh(2000/*,false*/);//传入false表示刷新失败
                getAdList();
                getNewsList();
            }
        });
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshlayout) {
                refreshlayout.finishLoadMore(2000/*,false*/);//传入false表示加载失败
                Toast.makeText(getActivity(),"没有更多数据",Toast.LENGTH_SHORT).show();
            }
        });
        getAdList();
        getNewsList();
        LinearLayout viewById = headerView.findViewById(R.id.linearLayout_python);
        viewById.setOnClickListener(v->
                Navigation.findNavController(v).navigate(R.id.action_navigation_home_to_pythonFragment));

        homeAdapter.setOnItemClickListener((adapter, view, position) -> {

            // 只有登录了才会执行这里面的代码
            AuthGuard.check(getContext(), Navigation.findNavController(getView()),()->{
                Bundle bundle = new Bundle();
                bundle.putString("url",homeAdapter.getData().get(position).getNewsUrl());
                Navigation.findNavController(view).navigate(R.id.action_navigation_home_to_webFragment,bundle);
            });
        });
        return root;
    }

    private void getAdList() {
        homeViewModel.getAdList().observe(getViewLifecycleOwner(), (newsBeans)->{
            banner.setAdapter(new ImageTitleNumAdapter(newsBeans));
            banner.setOnBannerListener(((data, position) -> {

                AuthGuard.check(getContext(), Navigation.findNavController(getView()),()->{

                    Bundle bundle = new Bundle();
                    bundle.putString("url",((NewsBean)data).getNewsUrl());
                    Navigation.findNavController(banner).navigate(R.id.action_navigation_home_to_webFragment,bundle);

                });

            }));
        });
    }

    private void getNewsList() {
        homeViewModel.getNewsList().observe(getViewLifecycleOwner(), (newsBeans)->{
            homeAdapter.setList(newsBeans);
        });
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}