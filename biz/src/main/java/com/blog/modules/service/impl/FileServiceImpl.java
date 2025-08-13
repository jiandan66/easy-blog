package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.modules.entity.FileEntity;
import com.blog.modules.entity.dto.FileDTO;
import com.blog.modules.entity.query.FileQuery;
import com.blog.modules.entity.vo.FileVO;
import com.blog.modules.mapper.FileMapper;
import com.blog.modules.service.FileService;
import com.blog.utils.PageResultsUtil;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 博客文件表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, FileEntity> implements FileService {

    /**
     * 新增文件数据
     *
     * @param fileDTO 文件数据
     * @return 新增结果
     */
    @Override
    public Boolean insertFile(FileDTO fileDTO) {
        FileEntity fileEntity = BeanUtil.copyProperties(fileDTO, FileEntity.class);
        fileEntity.setFileId(fileEntity.getFileId() != null ? fileEntity.getFileId() : IdUtil.getSnowflakeNextId());
        return fileEntity.insert();
    }

    /**
     * 根据文件摘要获取文件
     *
     * @param fileSha 文件摘要
     * @return 文件信息
     */
    @Override
    public FileEntity getFileByIdFileSha(String fileSha) {
        if (StrUtil.isNotEmpty(fileSha)) {
            return this.getOne(new LambdaQueryWrapper<FileEntity>().eq(FileEntity::getFileSha, fileSha));
        }
        return null;
    }

    /**
     * 删除文件
     *
     * @param fileId 文件id
     * @return 删除结果
     */
    @Override
    public Boolean deleteFile(String fileId) {
        return this.removeById(fileId);
    }

    /**
     * 分页查询文件
     *
     * @param fileQuery 查询参数
     * @return 文件列表
     */
    @Override
    public IPage<?> pageFile(FileQuery fileQuery) {
        return PageResultsUtil.conversionResults(page(fileQuery.getPage(), new QueryWrapper<FileEntity>().lambda()
                .orderByDesc(FileEntity::getCreateTime)), FileVO.class);
    }
}
