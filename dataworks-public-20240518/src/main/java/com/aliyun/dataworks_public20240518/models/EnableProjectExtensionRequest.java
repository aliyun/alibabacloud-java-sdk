// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class EnableProjectExtensionRequest extends TeaModel {
    /**
     * <p>The unique code of the extension. You can obtain the code of a custom extension from PagingInfo.Extensions returned by ListExtensions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a12bc3456789426e9f013ab456789def</p>
     */
    @NameInMap("ExtensionCode")
    public String extensionCode;

    /**
     * <p>The ID of the target workspace. The value must be a positive integer. You can view the ID in the workspace list of the DataWorks console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static EnableProjectExtensionRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableProjectExtensionRequest self = new EnableProjectExtensionRequest();
        return TeaModel.build(map, self);
    }

    public EnableProjectExtensionRequest setExtensionCode(String extensionCode) {
        this.extensionCode = extensionCode;
        return this;
    }
    public String getExtensionCode() {
        return this.extensionCode;
    }

    public EnableProjectExtensionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
