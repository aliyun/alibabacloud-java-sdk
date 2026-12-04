// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imagesearch20201214.models;

import com.aliyun.tea.*;

public class CompareSimilarByImageAdvanceRequest extends TeaModel {
    /**
     * <p>The name of the Image Search instance. The name can be up to 20 characters in length.
     * If you have purchased an Image Search instance, you can log on to the &lt;props=&quot;intl&quot;&gt;<a href="https://imagesearch.console.alibabacloud.com">Image Search console</a>&lt;props=&quot;china&quot;&gt;<a href="https://imagesearch.console.aliyun.com">Image Search console</a> to view the instance name.
     * If you have not purchased an Image Search instance, refer to <a href="https://help.aliyun.com/document_detail/179178.html">Activate the service</a> and <a href="https://help.aliyun.com/document_detail/66569.html">Create an instance</a>.</p>
     * <blockquote>
     * <p>The instance name here is not the instance ID. Distinguish between them when you use the instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demoinstance1</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The image content.</p>
     * <ul>
     * <li>The image size cannot exceed 4 MB.</li>
     * <li>Image formats: PNG, JPG, JPEG, BMP, GIF, WEBP, TIFF, and PPM.</li>
     * <li>The transmission wait time cannot exceed 5 seconds.
     * &lt;props=&quot;china&quot;&gt;</li>
     * <li>When the service type is product image search, generic image search, furniture and home furnishing image search, or industrial hardware image search, the image width and height must be greater than or equal to 100 pixels and less than or equal to 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>When the service type is trademark image search, the image width and height must be greater than or equal to 200 pixels and less than 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>When the service type is fabric image search, the image width and height must be greater than or equal to 448 pixels and less than or equal to 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li><p>When the service type is product image search or generic image search, the image width and height must be greater than or equal to 100 pixels and less than or equal to 4,096 pixels.</p>
     * </li>
     * <li><p>The image cannot contain rotation information.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p><strong>To call the operation by using an SDK:</strong> - Only SDK V3 is supported. You do not need to specify the PrimaryPicContent field. The SDK encapsulates this field into the PrimaryPicContentObject field and automatically converts it to Base64 encoding. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>. - The SDK does not support directly passing image URLs. SDK V3 provides an alternative method to upload images by URL. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAANSUhEUgAAAPcAAAEVCAYAAAA8d3NuAAAAAXNSR0IArs......RK5CYII=</p>
     */
    @NameInMap("PrimaryPicContent")
    public java.io.InputStream primaryPicContentObject;

    /**
     * <p>The image content.</p>
     * <ul>
     * <li>The image size cannot exceed 4 MB.</li>
     * <li>Image formats: PNG, JPG, JPEG, BMP, GIF, WEBP, TIFF, and PPM.</li>
     * <li>The transmission wait time cannot exceed 5 seconds.
     * &lt;props=&quot;china&quot;&gt;</li>
     * <li>When the service type is product image search, generic image search, furniture and home furnishing image search, or industrial hardware image search, the image width and height must be greater than or equal to 100 pixels and less than or equal to 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>When the service type is trademark image search, the image width and height must be greater than or equal to 200 pixels and less than 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>When the service type is fabric image search, the image width and height must be greater than or equal to 448 pixels and less than or equal to 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li><p>When the service type is product image search or generic image search, the image width and height must be greater than or equal to 100 pixels and less than or equal to 4,096 pixels.</p>
     * </li>
     * <li><p>The image cannot contain rotation information.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p><strong>To call the operation by using an SDK:</strong> - Only SDK V3 is supported. You do not need to specify the PrimaryPicContent field. The SDK encapsulates this field into the PrimaryPicContentObject field and automatically converts it to Base64 encoding. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>. - The SDK does not support directly passing image URLs. SDK V3 provides an alternative method to upload images by URL. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAANSUhEUgAAAPcAAAEVCAYAAAA8d3NuAAAAAXNSR0IArs......RK5CYII=</p>
     */
    @NameInMap("SecondaryPicContent")
    public java.io.InputStream secondaryPicContentObject;

    public static CompareSimilarByImageAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CompareSimilarByImageAdvanceRequest self = new CompareSimilarByImageAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public CompareSimilarByImageAdvanceRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public CompareSimilarByImageAdvanceRequest setPrimaryPicContentObject(java.io.InputStream primaryPicContentObject) {
        this.primaryPicContentObject = primaryPicContentObject;
        return this;
    }
    public java.io.InputStream getPrimaryPicContentObject() {
        return this.primaryPicContentObject;
    }

    public CompareSimilarByImageAdvanceRequest setSecondaryPicContentObject(java.io.InputStream secondaryPicContentObject) {
        this.secondaryPicContentObject = secondaryPicContentObject;
        return this;
    }
    public java.io.InputStream getSecondaryPicContentObject() {
        return this.secondaryPicContentObject;
    }

}
