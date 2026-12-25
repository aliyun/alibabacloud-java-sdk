// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ListingImagesGenerationRequest extends TeaModel {
    /**
     * <p>Specifies whether the first image has a white background. This parameter takes effect only when the suite type is mainImage and no reference images are provided. If set to true, the first image is generated with a white background. If reference images are provided, this parameter does not take effect. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("FirstImageWhiteBackground")
    public Boolean firstImageWhiteBackground;

    /**
     * <p>The product image URLs. Supports multiple specifications or angles for the same product. The lite mode supports up to 2 images, and the plus mode supports up to 5 images. We recommend using white-background images. The URLs must be publicly accessible over HTTP or HTTPS. Supported formats: JPG, JPEG, PNG, BMP, and WEBP. Resolution: 256 to 2,049 pixels per side. Maximum file size: 10 MB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;<a href="https://example.com/product.png%22%5D">https://example.com/product.png&quot;]</a></p>
     */
    @NameInMap("ImageUrl")
    public java.util.List<String> imageUrl;

    /**
     * <p>The generation mode. Valid values:</p>
     * <ul>
     * <li>plus: The only supported value.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>lite</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The product description. The length is 1 to 2,000 characters. It can include materials, specifications, usage, and actual selling points, which are used to generate the suite content.</p>
     * 
     * <strong>example:</strong>
     * <p>Ergonomic office chair with adjustable lumbar support</p>
     */
    @NameInMap("ProductDescription")
    public String productDescription;

    /**
     * <p>The product title. The length is 1 to 200 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Ergonomic Office Chair</p>
     */
    @NameInMap("ProductTitle")
    public String productTitle;

    /**
     * <p>The aspect ratio. Valid values: 1:1, 2:3, 3:2, 3:4, 4:3, 9:16, and 16:9. This parameter takes effect only for main images and detail images. Both A+ types use fixed sizes, so this parameter does not take effect for A+ images. Default value: 1:1.</p>
     * 
     * <strong>example:</strong>
     * <p>1:1</p>
     */
    @NameInMap("Ratio")
    public String ratio;

    /**
     * <p>The layout reference images for each page. If specified, the number of images must equal RequestedImageCount, and the images correspond to each page in array order. Currently, this parameter references the structural layout, while the overall style is provided by separate style text. Upload as many images as you need to generate. Maximum number of images: 8.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;<a href="https://example.com/reference.png%22%5D">https://example.com/reference.png&quot;]</a></p>
     */
    @NameInMap("ReferenceImageUrl")
    public java.util.List<String> referenceImageUrl;

    /**
     * <p>The number of images to generate. When no reference images are provided, the valid values are integers from 4 to 8. Default value: 6.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("RequestedImageCount")
    public Integer requestedImageCount;

    /**
     * <p>The resolution. Valid values:</p>
     * <ul>
     * <li>1K: 1K resolution.</li>
     * <li>2K: 2K resolution.
     * This parameter is required for non-A+ suites. It does not take effect when SuiteType is set to aplus or aplusProWeb.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1K</p>
     */
    @NameInMap("Resolution")
    public String resolution;

    /**
     * <p>The suite image type. Valid values:</p>
     * <ul>
     * <li>mainImage: Main image.</li>
     * <li>detailImage: Detail image.</li>
     * <li>aplus: Standard A+ image.</li>
     * <li>aplusProWeb: Premium A+ image for web.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mainImage</p>
     */
    @NameInMap("SuiteType")
    public String suiteType;

    /**
     * <p>The target language code. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.</li>
     * <li>de: German.</li>
     * <li>fr: French.</li>
     * <li>ru: Russian.</li>
     * <li>it: Italian.</li>
     * <li>es: Spanish.</li>
     * <li>ko: Korean.</li>
     * <li>th: Thai.</li>
     * <li>pt: Portuguese.</li>
     * <li>ms: Malay.</li>
     * <li>nl: Dutch.</li>
     * <li>pl: Polish.</li>
     * <li>sv: Swedish.</li>
     * <li>tr: Turkish.</li>
     * <li>ja: Japanese.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("TargetLanguage")
    public String targetLanguage;

    public static ListingImagesGenerationRequest build(java.util.Map<String, ?> map) throws Exception {
        ListingImagesGenerationRequest self = new ListingImagesGenerationRequest();
        return TeaModel.build(map, self);
    }

    public ListingImagesGenerationRequest setFirstImageWhiteBackground(Boolean firstImageWhiteBackground) {
        this.firstImageWhiteBackground = firstImageWhiteBackground;
        return this;
    }
    public Boolean getFirstImageWhiteBackground() {
        return this.firstImageWhiteBackground;
    }

    public ListingImagesGenerationRequest setImageUrl(java.util.List<String> imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    public java.util.List<String> getImageUrl() {
        return this.imageUrl;
    }

    public ListingImagesGenerationRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public ListingImagesGenerationRequest setProductDescription(String productDescription) {
        this.productDescription = productDescription;
        return this;
    }
    public String getProductDescription() {
        return this.productDescription;
    }

    public ListingImagesGenerationRequest setProductTitle(String productTitle) {
        this.productTitle = productTitle;
        return this;
    }
    public String getProductTitle() {
        return this.productTitle;
    }

    public ListingImagesGenerationRequest setRatio(String ratio) {
        this.ratio = ratio;
        return this;
    }
    public String getRatio() {
        return this.ratio;
    }

    public ListingImagesGenerationRequest setReferenceImageUrl(java.util.List<String> referenceImageUrl) {
        this.referenceImageUrl = referenceImageUrl;
        return this;
    }
    public java.util.List<String> getReferenceImageUrl() {
        return this.referenceImageUrl;
    }

    public ListingImagesGenerationRequest setRequestedImageCount(Integer requestedImageCount) {
        this.requestedImageCount = requestedImageCount;
        return this;
    }
    public Integer getRequestedImageCount() {
        return this.requestedImageCount;
    }

    public ListingImagesGenerationRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public ListingImagesGenerationRequest setSuiteType(String suiteType) {
        this.suiteType = suiteType;
        return this;
    }
    public String getSuiteType() {
        return this.suiteType;
    }

    public ListingImagesGenerationRequest setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
        return this;
    }
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

}
