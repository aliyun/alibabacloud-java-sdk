// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceAttributeCheckAdvanceRequest extends TeaModel {
    @NameInMap("MerchantUserId")
    public String merchantUserId;

    @NameInMap("SourceFacePicture")
    public String sourceFacePicture;

    @NameInMap("SourceFacePictureFile")
    public java.io.InputStream sourceFacePictureFileObject;

    @NameInMap("SourceFacePictureUrl")
    public String sourceFacePictureUrl;

    public static FaceAttributeCheckAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        FaceAttributeCheckAdvanceRequest self = new FaceAttributeCheckAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public FaceAttributeCheckAdvanceRequest setMerchantUserId(String merchantUserId) {
        this.merchantUserId = merchantUserId;
        return this;
    }
    public String getMerchantUserId() {
        return this.merchantUserId;
    }

    public FaceAttributeCheckAdvanceRequest setSourceFacePicture(String sourceFacePicture) {
        this.sourceFacePicture = sourceFacePicture;
        return this;
    }
    public String getSourceFacePicture() {
        return this.sourceFacePicture;
    }

    public FaceAttributeCheckAdvanceRequest setSourceFacePictureFileObject(java.io.InputStream sourceFacePictureFileObject) {
        this.sourceFacePictureFileObject = sourceFacePictureFileObject;
        return this;
    }
    public java.io.InputStream getSourceFacePictureFileObject() {
        return this.sourceFacePictureFileObject;
    }

    public FaceAttributeCheckAdvanceRequest setSourceFacePictureUrl(String sourceFacePictureUrl) {
        this.sourceFacePictureUrl = sourceFacePictureUrl;
        return this;
    }
    public String getSourceFacePictureUrl() {
        return this.sourceFacePictureUrl;
    }

}
