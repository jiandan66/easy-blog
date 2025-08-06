package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.constant.GlobalConstant;
import com.blog.enums.UserStatusEnum;
import com.blog.modules.entity.UserEntity;
import com.blog.modules.entity.dto.UserDTO;
import com.blog.modules.entity.query.UserQuery;
import com.blog.modules.entity.vo.UserVO;
import com.blog.modules.mapper.UserMapper;
import com.blog.modules.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * <p>
 * user;用户表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements UserService {


    /**
     * 新增用户
     *
     * @param userDTO 用户dto
     * @return 是否成功
     */
    @Override
    public Boolean insertUser(UserDTO userDTO) {
        UserEntity userEntity = BeanUtil.copyProperties(userDTO, UserEntity.class);
        userEntity.setUserId(IdUtil.getSnowflakeNextId());
        userEntity.setCreateTime(DateUtil.date().toLocalDateTime());
        // 默认未删除
        userEntity.setDeleteFlag(GlobalConstant.DELETE_FLAG_NO);
        // 默认账户状态激活
        userEntity.setUserStatus(UserStatusEnum.DISABLED.getValue());
        return save(userEntity);
    }

    /**
     * 修改用户信息
     *
     * @param userDTO 用户数据
     * @return 是否成功
     */
    @Override
    public Boolean updateUserByUserId(UserDTO userDTO) {
        UserEntity userEntity = BeanUtil.copyProperties(userDTO, UserEntity.class);
        userEntity.setUpdateTime(DateUtil.date().toLocalDateTime());
        return updateById(userEntity);
    }

    /**
     * 删除用户
     *
     * @param userId userId
     * @return 是否成功
     */
    @Override
    public Boolean deleteUserByUserId(String userId) {
        UserDTO userDTO = new UserDTO();
        userDTO.setUserId(Long.valueOf(userId));
        userDTO.setDeleteFlag(GlobalConstant.DELETE_FLAG_YES);
        return updateUserByUserId(userDTO);
    }

    /**
     * 启用或禁用用户
     *
     * @param userId userId
     * @return 是否成功
     */
    @Override
    public Boolean enabledOrDisabledUser(String userId) {
        UserDTO userDTO = getUserByUserId(userId);
        if (userDTO != null) {
            userDTO.setUserStatus(UserStatusEnum.DISABLED.getValue().equals(userDTO.getUserStatus()) ? UserStatusEnum.DISABLED.getValue() : UserStatusEnum.ORDINARY.getValue());
            return updateById(BeanUtil.copyProperties(userDTO, UserEntity.class));
        }
        return false;
    }

    /**
     * 获取用户信息
     *
     * @param userId userId
     * @return 用户信息
     */
    @Override
    public UserDTO getUserByUserId(String userId) {
        return BeanUtil.copyProperties(getById(userId), UserDTO.class);
    }

    /**
     * 获取用户分页列表
     *
     * @param userQuery 用户查询对象
     * @return 分页列表
     */
    @Override
    public IPage<?> pageUser(UserQuery userQuery) {
        Page page = page(userQuery.getPage(), new QueryWrapper<UserEntity>()
                .lambda()
                .eq(UserEntity::getDeleteFlag, GlobalConstant.DELETE_FLAG_YES)
                .like(StrUtil.isNotBlank(userQuery.getNickname()), UserEntity::getNickname, userQuery.getNickname())
                .orderByDesc(UserEntity::getCreateTime));
        page.setRecords(BeanUtil.copyToList(page.getRecords(), UserVO.class));
        return page;
    }

}
