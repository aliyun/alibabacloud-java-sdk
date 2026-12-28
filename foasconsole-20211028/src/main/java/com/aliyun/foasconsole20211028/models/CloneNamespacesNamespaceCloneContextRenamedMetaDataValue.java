// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CloneNamespacesNamespaceCloneContextRenamedMetaDataValue extends TeaModel {
    /**
     * <p>The original name of the metadata object.</p>
     * 
     * <strong>example:</strong>
     * <p>example-catalog</p>
     */
    @NameInMap("OriginalName")
    public String originalName;

    /**
     * <p>The new name of the metadata object in the target project namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>example-catalog-copy</p>
     */
    @NameInMap("NewName")
    public String newName;

    public static CloneNamespacesNamespaceCloneContextRenamedMetaDataValue build(java.util.Map<String, ?> map) throws Exception {
        CloneNamespacesNamespaceCloneContextRenamedMetaDataValue self = new CloneNamespacesNamespaceCloneContextRenamedMetaDataValue();
        return TeaModel.build(map, self);
    }

    public CloneNamespacesNamespaceCloneContextRenamedMetaDataValue setOriginalName(String originalName) {
        this.originalName = originalName;
        return this;
    }
    public String getOriginalName() {
        return this.originalName;
    }

    public CloneNamespacesNamespaceCloneContextRenamedMetaDataValue setNewName(String newName) {
        this.newName = newName;
        return this;
    }
    public String getNewName() {
        return this.newName;
    }

}
