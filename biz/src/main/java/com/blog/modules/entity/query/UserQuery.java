package com.blog.modules.entity.query;

import com.blog.base.BaseQueryForm;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = true)
public class UserQuery extends BaseQueryForm {

    private String nickname;

    private String email;

}
