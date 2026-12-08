// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetSamlIdpMetadataRequest extends TeaModel {
    /**
     * <p>The ID of the office network for which you want to query the SAML IdP metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-66xxxx</p>
     */
    @NameInMap("DirectoryId")
    public String directoryId;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetSamlIdpMetadataRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSamlIdpMetadataRequest self = new GetSamlIdpMetadataRequest();
        return TeaModel.build(map, self);
    }

    public GetSamlIdpMetadataRequest setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
        return this;
    }
    public String getDirectoryId() {
        return this.directoryId;
    }

    public GetSamlIdpMetadataRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
