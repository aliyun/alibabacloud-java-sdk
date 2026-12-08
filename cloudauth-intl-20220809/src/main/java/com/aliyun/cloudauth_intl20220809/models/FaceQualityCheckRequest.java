// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceQualityCheckRequest extends TeaModel {
    @NameInMap("MerchantUserId")
    public String merchantUserId;

    @NameInMap("SourceFacePicture")
    public String sourceFacePicture;

    @NameInMap("SourceFacePictureFile")
    public String sourceFacePictureFile;

    @NameInMap("SourceFacePictureUrl")
    public String sourceFacePictureUrl;

    public static FaceQualityCheckRequest build(java.util.Map<String, ?> map) throws Exception {
        FaceQualityCheckRequest self = new FaceQualityCheckRequest();
        return TeaModel.build(map, self);
    }

    public FaceQualityCheckRequest setMerchantUserId(String merchantUserId) {
        this.merchantUserId = merchantUserId;
        return this;
    }
    public String getMerchantUserId() {
        return this.merchantUserId;
    }

    public FaceQualityCheckRequest setSourceFacePicture(String sourceFacePicture) {
        this.sourceFacePicture = sourceFacePicture;
        return this;
    }
    public String getSourceFacePicture() {
        return this.sourceFacePicture;
    }

    public FaceQualityCheckRequest setSourceFacePictureFile(String sourceFacePictureFile) {
        this.sourceFacePictureFile = sourceFacePictureFile;
        return this;
    }
    public String getSourceFacePictureFile() {
        return this.sourceFacePictureFile;
    }

    public FaceQualityCheckRequest setSourceFacePictureUrl(String sourceFacePictureUrl) {
        this.sourceFacePictureUrl = sourceFacePictureUrl;
        return this;
    }
    public String getSourceFacePictureUrl() {
        return this.sourceFacePictureUrl;
    }

}
