package com.cy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cy.domain.Menu;
import com.cy.domain.User;
import com.cy.mapper.MenuMapper;
import com.cy.mapper.RolemenuMapper;
import com.cy.mapper.UserMapper;
import com.cy.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cy.utils.Jwt;
import com.cy.utils.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private RolemenuMapper roleMenuMapper;



    @Autowired
    private Jwt jwt;


    @Override
    public ResultVo login(User user) {
        LambdaQueryWrapper<User> lqw = new LambdaQueryWrapper<>();
        lqw.eq(User::getUsername, user.getUsername()).eq(User::getPassword, user.getPassword());
        //User user1 = userMapper.selectOne(lqw);
        User user1 = getOne(lqw);

        if (user1 != null) {
            //根据用户角色获取当前用户的菜单
            //①获取得到角色对应的role_id
            QueryWrapper listRoleQw = new QueryWrapper();
            listRoleQw.eq("user_id", user1.getUserId());
            listRoleQw.select("menu");
            //selectObjs只返回第一列，第一个字段也就是id list
            List<Integer> menuIds = roleMenuMapper.selectObjs(listRoleQw);
            //②根据menu_id查询一级菜单列表
            List<Menu> menus = menuMapper.selectBatchIds(menuIds);
            //③查询子菜单
            for (Menu menu:menus) {
                LambdaQueryWrapper<Menu> listMenuLqw = new LambdaQueryWrapper<>();
                listMenuLqw.eq(Menu::getParentId, menu.getId());
                menu.setChildren(menuMapper.selectList(listMenuLqw));
            }
            //将一二级菜单进行组装
            user1.setMenuList(menus);
            String token = jwt.createToken(user1.getUsername());
            return ResultVo.ok(user1, token);
        }
        return ResultVo.fail("用户名或密码错误");
    }
    }

