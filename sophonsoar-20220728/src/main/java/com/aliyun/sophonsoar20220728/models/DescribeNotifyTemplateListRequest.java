// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sophonsoar20220728.models;

import com.aliyun.tea.*;

public class DescribeNotifyTemplateListRequest extends TeaModel {
    /**
     * <p>The language type for the request and response messages. Valid values:</p>
     * <ul>
     * <li><p><strong>zh</strong> (default): Chinese.</p>
     * </li>
     * <li><p><strong>en</strong>: English.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The user ID used when an administrator switches to the perspective of another member.</p>
     * 
     * <strong>example:</strong>
     * <p>137602425xxx8726</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type. Default value: 0. Valid values:</p>
     * <ul>
     * <li>0: the view of the current Alibaba Cloud account.</li>
     * <li>1: the view of all accounts within the enterprise.
     * Note: The actual value of this parameter is an integer in string format (such as &quot;0&quot; or &quot;1&quot;). Pass a string value instead of an integer type.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RoleType")
    public String roleType;

    public static DescribeNotifyTemplateListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotifyTemplateListRequest self = new DescribeNotifyTemplateListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeNotifyTemplateListRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeNotifyTemplateListRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public DescribeNotifyTemplateListRequest setRoleType(String roleType) {
        this.roleType = roleType;
        return this;
    }
    public String getRoleType() {
        return this.roleType;
    }

}
