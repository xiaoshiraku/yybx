package com.cy.service;

import com.cy.domain.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cy.utils.ResultVo;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
public interface IUserService extends IService<User> {
    ResultVo login(User user);
}
