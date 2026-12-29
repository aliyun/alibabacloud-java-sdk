// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class WebofficeUser extends TeaModel {
    /**
     * <p>The URL of the profile picture. This field is customizable. You can specify a business-related profile picture URL. The user information is displayed on the WebOffice page.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://example.com/?id=user1">http://example.com/?id=user1</a></p>
     */
    @NameInMap("Avatar")
    public String avatar;

    /**
     * <p>The user ID. This field is customizable. You can specify a business-related user ID. The user information is displayed on the WebOffice page. The value consists of letters and digits and cannot exceed 15 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>user1</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The username. This field is customizable. You can specify a business-related username. The user information is displayed on the WebOffice page. The naming rules are as follows:</p>
     * <ul>
     * <li><p>The value can contain only digits, uppercase and lowercase letters, hyphens (-), underscores (_), plus signs (+), forward slashes (/), equal signs (=), and at signs (@).</p>
     * </li>
     * <li><p>The value cannot exceed 32 characters in length.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>test-user1</p>
     */
    @NameInMap("Name")
    public String name;

    public static WebofficeUser build(java.util.Map<String, ?> map) throws Exception {
        WebofficeUser self = new WebofficeUser();
        return TeaModel.build(map, self);
    }

    public WebofficeUser setAvatar(String avatar) {
        this.avatar = avatar;
        return this;
    }
    public String getAvatar() {
        return this.avatar;
    }

    public WebofficeUser setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public WebofficeUser setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
