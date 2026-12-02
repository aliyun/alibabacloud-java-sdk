// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateRCSAssetRequest extends TeaModel {
    /**
     * <p>The OSS key of the asset file. After you obtain the OSS configurations by calling the GetOSSInfoForUploadFile operation and upload the file directly to OSS, pass the returned ossKey value. This parameter is required and can be up to 512 characters in length.</p>
     * <p>For more information about how to upload a file to OSS and obtain the AssetFileOssKey, see <a href="https://www.alibabacloud.com/help/en/sms/upload-files-through-oss">Upload files to OSS</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>media/image_20260101.jpg</p>
     */
    @NameInMap("AssetFileOssKey")
    public String assetFileOssKey;

    /**
     * <p>The type of the asset file. This parameter is required. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Image. Supported formats include JPG, JPEG, PNG, BMP, and GIF. The maximum size is 20 MB.</li>
     * <li><strong>2</strong>: Audio. Supported formats include AMR, MP3, M4A, and AAC. The maximum size is 20 MB.</li>
     * <li><strong>3</strong>: Video. Supported formats include 3GP, MP4, and WEBM. The maximum size is 20 MB.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AssetFileType")
    public Long assetFileType;

    /**
     * <p>The signature name. This parameter is required and can be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The OSS key of the thumbnail file. This parameter is optional for images, but required for audio and video files. Supported formats include JPG, JPEG, PNG, and BMP. The maximum size is 64 KB. The value can be up to 512 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>media/thumb_20260101.jpg</p>
     */
    @NameInMap("ThumbnailFileOssKey")
    public String thumbnailFileOssKey;

    public static CreateRCSAssetRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRCSAssetRequest self = new CreateRCSAssetRequest();
        return TeaModel.build(map, self);
    }

    public CreateRCSAssetRequest setAssetFileOssKey(String assetFileOssKey) {
        this.assetFileOssKey = assetFileOssKey;
        return this;
    }
    public String getAssetFileOssKey() {
        return this.assetFileOssKey;
    }

    public CreateRCSAssetRequest setAssetFileType(Long assetFileType) {
        this.assetFileType = assetFileType;
        return this;
    }
    public Long getAssetFileType() {
        return this.assetFileType;
    }

    public CreateRCSAssetRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public CreateRCSAssetRequest setThumbnailFileOssKey(String thumbnailFileOssKey) {
        this.thumbnailFileOssKey = thumbnailFileOssKey;
        return this;
    }
    public String getThumbnailFileOssKey() {
        return this.thumbnailFileOssKey;
    }

}
