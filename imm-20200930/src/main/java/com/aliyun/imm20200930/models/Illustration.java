// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class Illustration extends TeaModel {
    @NameInMap("ImageIndex")
    public Integer imageIndex;

    @NameInMap("ImagePath")
    public String imagePath;

    @NameInMap("NormalizedBox")
    public java.util.List<Float> normalizedBox;

    @NameInMap("PageNumber")
    public Integer pageNumber;

    @NameInMap("Text")
    public String text;

    @NameInMap("Type")
    public String type;

    public static Illustration build(java.util.Map<String, ?> map) throws Exception {
        Illustration self = new Illustration();
        return TeaModel.build(map, self);
    }

    public Illustration setImageIndex(Integer imageIndex) {
        this.imageIndex = imageIndex;
        return this;
    }
    public Integer getImageIndex() {
        return this.imageIndex;
    }

    public Illustration setImagePath(String imagePath) {
        this.imagePath = imagePath;
        return this;
    }
    public String getImagePath() {
        return this.imagePath;
    }

    public Illustration setNormalizedBox(java.util.List<Float> normalizedBox) {
        this.normalizedBox = normalizedBox;
        return this;
    }
    public java.util.List<Float> getNormalizedBox() {
        return this.normalizedBox;
    }

    public Illustration setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public Illustration setText(String text) {
        this.text = text;
        return this;
    }
    public String getText() {
        return this.text;
    }

    public Illustration setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
