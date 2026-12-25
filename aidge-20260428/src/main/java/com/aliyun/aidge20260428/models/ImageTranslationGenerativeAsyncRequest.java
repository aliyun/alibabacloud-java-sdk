// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ImageTranslationGenerativeAsyncRequest extends TeaModel {
    /**
     * <p>The custom translation style prompt, which includes the translation domain, tone, expression style, and terminology preferences. The prompt cannot exceed 200 words.</p>
     * 
     * <strong>example:</strong>
     * <p>Fashion product descriptions</p>
     */
    @NameInMap("DomainHint")
    public String domainHint;

    /**
     * <p>The ID of the intervention glossary. You must create the glossary in the console and provide its ID. If this parameter is left empty, the translation results are not modified.</p>
     * 
     * <strong>example:</strong>
     * <p>glossary_1</p>
     */
    @NameInMap("Glossary")
    public String glossary;

    /**
     * <ul>
     * <li>Image URL: The image must be accessible over the Internet.   </li>
     * <li>Format: PNG, JPEG, JPG, BMP, or WebP.   </li>
     * <li>Resolution and size: The width and height cannot exceed 5,000 × 5,000 pixels. The size of the original file cannot exceed 10 MB.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/image.jpg">https://example.com/image.jpg</a></p>
     */
    @NameInMap("ImageUrl")
    public String imageUrl;

    /**
     * <p>Specifies whether to translate the text on the subject of the image. Default value: false. If you set this parameter to false, subject information such as the product name is not translated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludingProductArea")
    public Boolean includingProductArea;

    /**
     * <p>The source language code. Set this parameter to auto for automatic detection. For supported language pairs, see the following sections.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("SourceLanguage")
    public String sourceLanguage;

    /**
     * <p>The target language code. For supported language pairs, see the following sections.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("TargetLanguage")
    public String targetLanguage;

    /**
     * <p>Specifies whether to translate the brand name in the image. Default value: false, which indicates that the brand name is not translated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("TranslatingBrandInTheProduct")
    public Boolean translatingBrandInTheProduct;

    public static ImageTranslationGenerativeAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        ImageTranslationGenerativeAsyncRequest self = new ImageTranslationGenerativeAsyncRequest();
        return TeaModel.build(map, self);
    }

    public ImageTranslationGenerativeAsyncRequest setDomainHint(String domainHint) {
        this.domainHint = domainHint;
        return this;
    }
    public String getDomainHint() {
        return this.domainHint;
    }

    public ImageTranslationGenerativeAsyncRequest setGlossary(String glossary) {
        this.glossary = glossary;
        return this;
    }
    public String getGlossary() {
        return this.glossary;
    }

    public ImageTranslationGenerativeAsyncRequest setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    public String getImageUrl() {
        return this.imageUrl;
    }

    public ImageTranslationGenerativeAsyncRequest setIncludingProductArea(Boolean includingProductArea) {
        this.includingProductArea = includingProductArea;
        return this;
    }
    public Boolean getIncludingProductArea() {
        return this.includingProductArea;
    }

    public ImageTranslationGenerativeAsyncRequest setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
        return this;
    }
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public ImageTranslationGenerativeAsyncRequest setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
        return this;
    }
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public ImageTranslationGenerativeAsyncRequest setTranslatingBrandInTheProduct(Boolean translatingBrandInTheProduct) {
        this.translatingBrandInTheProduct = translatingBrandInTheProduct;
        return this;
    }
    public Boolean getTranslatingBrandInTheProduct() {
        return this.translatingBrandInTheProduct;
    }

}
