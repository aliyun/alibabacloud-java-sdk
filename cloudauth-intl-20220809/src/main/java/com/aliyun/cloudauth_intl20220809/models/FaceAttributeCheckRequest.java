// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceAttributeCheckRequest extends TeaModel {
    @NameInMap("MerchantUserId")
    public String merchantUserId;

    @NameInMap("SourceFacePicture")
    public String sourceFacePicture;

    @NameInMap("SourceFacePictureFile")
    public String sourceFacePictureFile;

    @NameInMap("SourceFacePictureUrl")
    public String sourceFacePictureUrl;

    public static FaceAttributeCheckRequest build(java.util.Map<String, ?> map) throws Exception {
        FaceAttributeCheckRequest self = new FaceAttributeCheckRequest();
        return TeaModel.build(map, self);
    }

    public FaceAttributeCheckRequest setMerchantUserId(String merchantUserId) {
        this.merchantUserId = merchantUserId;
        return this;
    }
    public String getMerchantUserId() {
        return this.merchantUserId;
    }

    public FaceAttributeCheckRequest setSourceFacePicture(String sourceFacePicture) {
        this.sourceFacePicture = sourceFacePicture;
        return this;
    }
    public String getSourceFacePicture() {
        return this.sourceFacePicture;
    }

    public FaceAttributeCheckRequest setSourceFacePictureFile(String sourceFacePictureFile) {
        this.sourceFacePictureFile = sourceFacePictureFile;
        return this;
    }
    public String getSourceFacePictureFile() {
        return this.sourceFacePictureFile;
    }

    public FaceAttributeCheckRequest setSourceFacePictureUrl(String sourceFacePictureUrl) {
        this.sourceFacePictureUrl = sourceFacePictureUrl;
        return this;
    }
    public String getSourceFacePictureUrl() {
        return this.sourceFacePictureUrl;
    }

}
