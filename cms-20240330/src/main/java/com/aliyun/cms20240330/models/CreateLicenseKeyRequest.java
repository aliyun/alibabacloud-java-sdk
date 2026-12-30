// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateLicenseKeyRequest extends TeaModel {
    /**
     * <p>The purpose description of the collection credential. The description can be up to 256 characters in length. The server removes leading and trailing whitespace. A blank description is treated as not provided.</p>
     * 
     * <strong>example:</strong>
     * <p>Application collection credential</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the collection credential. The name is case-sensitive and must be 1 to 32 characters in length. It can contain only letters, digits, underscores (_), and hyphens (-). Only system_initial indicates the initial system credential. initial and default can be used as regular names.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>prod01</p>
     */
    @NameInMap("keyName")
    public String keyName;

    public static CreateLicenseKeyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLicenseKeyRequest self = new CreateLicenseKeyRequest();
        return TeaModel.build(map, self);
    }

    public CreateLicenseKeyRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateLicenseKeyRequest setKeyName(String keyName) {
        this.keyName = keyName;
        return this;
    }
    public String getKeyName() {
        return this.keyName;
    }

}
