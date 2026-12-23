// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ChangeUserLangRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>Sets the language. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("UserLang")
    public String userLang;

    public static ChangeUserLangRequest build(java.util.Map<String, ?> map) throws Exception {
        ChangeUserLangRequest self = new ChangeUserLangRequest();
        return TeaModel.build(map, self);
    }

    public ChangeUserLangRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ChangeUserLangRequest setUserLang(String userLang) {
        this.userLang = userLang;
        return this;
    }
    public String getUserLang() {
        return this.userLang;
    }

}
