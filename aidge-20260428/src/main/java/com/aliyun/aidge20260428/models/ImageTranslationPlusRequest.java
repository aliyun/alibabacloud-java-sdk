// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ImageTranslationPlusRequest extends TeaModel {
    /**
     * <p>The custom translation style prompt, which includes the translation domain, tone, expression style, and terminology preferences. The prompt must not exceed 200 words.</p>
     * 
     * <strong>example:</strong>
     * <p>DomainHint</p>
     */
    @NameInMap("DomainHint")
    public String domainHint;

    /**
     * <p>The ID of the intervention glossary. You must create the glossary in the console and provide its ID. If this parameter is left empty, the translation results are not modified.</p>
     * 
     * <strong>example:</strong>
     * <p>glossary-001</p>
     */
    @NameInMap("Glossary")
    public String glossary;

    /**
     * <ul>
     * <li>Image URL: The image must be accessible over the Internet.   </li>
     * <li>Format: PNG, JPEG, JPG, BMP, or WebP.   </li>
     * <li>Pixels: The aspect ratio must be less than or equal to 10, and the length of a single side must be between 15 pixels and 8,000 pixels.   </li>
     * <li>File size: The original file size must be less than or equal to 10 MB.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://img.alicdn.com/example.png">https://img.alicdn.com/example.png</a></p>
     */
    @NameInMap("ImageUrl")
    public String imageUrl;

    /**
     * <p>Specifies whether to translate the text on the image subject. Default value: false. If you set this parameter to false, the subject information such as the product name is not translated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludingProductArea")
    public Boolean includingProductArea;

    /**
     * <p>The source language code. Automatic detection is supported when this parameter is set to auto. For supported language pairs, see the following sections.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("SourceLanguage")
    public String sourceLanguage;

    /**
     * <p>The target language code. For supported language pairs, see the following section.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("TargetLanguage")
    public String targetLanguage;

    /**
     * <p>Specifies whether to translate brand names in the image. Default value: false, which indicates that brand names are not translated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("TranslatingBrandInTheProduct")
    public Boolean translatingBrandInTheProduct;

    /**
     * <p>Specifies whether to return layout information such as the position, font, and color of the text.<br>If you set this parameter to true, layer information is returned, and you can connect to an image editor for secondary editing. Default value: false.<br>If you set this parameter to true, the response additionally returns the editor protocol Data.GenFiles, which includes the original image SrcImage, editor details EditInfo, and translation results ResultList. For complete field descriptions, see the image translation editor protocol.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UseImageEditor")
    public Boolean useImageEditor;

    public static ImageTranslationPlusRequest build(java.util.Map<String, ?> map) throws Exception {
        ImageTranslationPlusRequest self = new ImageTranslationPlusRequest();
        return TeaModel.build(map, self);
    }

    public ImageTranslationPlusRequest setDomainHint(String domainHint) {
        this.domainHint = domainHint;
        return this;
    }
    public String getDomainHint() {
        return this.domainHint;
    }

    public ImageTranslationPlusRequest setGlossary(String glossary) {
        this.glossary = glossary;
        return this;
    }
    public String getGlossary() {
        return this.glossary;
    }

    public ImageTranslationPlusRequest setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    public String getImageUrl() {
        return this.imageUrl;
    }

    public ImageTranslationPlusRequest setIncludingProductArea(Boolean includingProductArea) {
        this.includingProductArea = includingProductArea;
        return this;
    }
    public Boolean getIncludingProductArea() {
        return this.includingProductArea;
    }

    public ImageTranslationPlusRequest setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
        return this;
    }
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public ImageTranslationPlusRequest setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
        return this;
    }
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public ImageTranslationPlusRequest setTranslatingBrandInTheProduct(Boolean translatingBrandInTheProduct) {
        this.translatingBrandInTheProduct = translatingBrandInTheProduct;
        return this;
    }
    public Boolean getTranslatingBrandInTheProduct() {
        return this.translatingBrandInTheProduct;
    }

    public ImageTranslationPlusRequest setUseImageEditor(Boolean useImageEditor) {
        this.useImageEditor = useImageEditor;
        return this;
    }
    public Boolean getUseImageEditor() {
        return this.useImageEditor;
    }

}
