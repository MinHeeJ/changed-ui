package com.cms.folder;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FolderMapper extends BaseMapper<Folder> {

    List<Folder> selectRootFolders();

    List<Folder> selectChildren(@Param("folderCode") String folderCode);

    @Select("SELECT COALESCE(MAX(sort), 0) FROM cms_folder WHERE parent_folder_code = #{parentFolderCode} AND del_flag = FALSE")
    Integer selectMaxSortByParentFolderCode(@Param("parentFolderCode") String parentFolderCode);

    @Select("SELECT COUNT(*) FROM cms_folder WHERE parent_folder_code = #{folderCode} AND active = TRUE AND del_flag = FALSE")
    long countActiveChildren(@Param("folderCode") String folderCode);

    @Select("SELECT COUNT(*) FROM cms_folder WHERE folder_code = #{folderCode} AND active = TRUE AND del_flag = FALSE")
    long countActiveFolderByCode(@Param("folderCode") String folderCode);
}
