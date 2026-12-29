.class public Lcom/qingying/LoginActivity;
.super Landroid/app/Activity;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# static fields
.field private static final MODE_LOGIN:I = 0x0

.field private static final MODE_REGISTER:I = 0x1


# instance fields
.field private accountsBox:Landroid/widget/LinearLayout;

.field private accountsList:Landroid/widget/LinearLayout;

.field private confirmInput:Landroid/widget/EditText;

.field private emailInput:Landroid/widget/EditText;

.field private errorText:Landroid/widget/TextView;

.field private mode:I

.field private passwordInput:Landroid/widget/EditText;

.field private submitBtn:Landroid/widget/TextView;

.field private switchBtn:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/qingying/LoginActivity;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/LoginActivity;->lambda$onCreate$2(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$000(Lcom/qingying/LoginActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/LoginActivity;->errorText:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method private applyMode()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v2, v1

    .line 9
    :goto_0
    iget-object v0, p0, Lcom/qingying/LoginActivity;->confirmInput:Landroid/widget/EditText;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    const/16 v1, 0x8

    .line 15
    .line 16
    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 20
    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    const-string v1, "\u81f3\u5c11 6 \u4f4d"

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    const-string v1, "\u8f93\u5165\u5bc6\u7801"

    .line 27
    .line 28
    :goto_2
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 32
    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    const/4 v1, 0x5

    .line 36
    goto :goto_3

    .line 37
    :cond_3
    const/4 v1, 0x6

    .line 38
    :goto_3
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setImeOptions(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/qingying/LoginActivity;->submitBtn:Landroid/widget/TextView;

    .line 42
    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    const-string v1, "\u6ce8\u518c\u5e76\u767b\u5f55"

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_4
    const-string v1, "\u767b\u5f55"

    .line 49
    .line 50
    :goto_4
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/qingying/LoginActivity;->switchBtn:Landroid/widget/TextView;

    .line 54
    .line 55
    if-eqz v2, :cond_5

    .line 56
    .line 57
    const-string v1, "\u5df2\u6709\u8d26\u53f7\uff1f\u53bb\u767b\u5f55"

    .line 58
    .line 59
    goto :goto_5

    .line 60
    :cond_5
    const-string v1, "\u6ca1\u6709\u8d26\u53f7\uff1f\u7acb\u5373\u6ce8\u518c"

    .line 61
    .line 62
    :goto_5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    sget v0, Lcom/qingying/R$id;->loginSubtitle:I

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/TextView;

    .line 72
    .line 73
    if-eqz v2, :cond_6

    .line 74
    .line 75
    const-string v1, "\u9996\u6b21\u4f7f\u7528\u8bf7\u6ce8\u518c\u90ae\u7bb1\u8d26\u53f7\uff0c\u539f\u6709\u6536\u85cf\u4e0e\u8fdb\u5ea6\u4f1a\u81ea\u52a8\u5e26\u5165"

    .line 76
    .line 77
    goto :goto_6

    .line 78
    :cond_6
    const-string v1, "\u90ae\u7bb1\u767b\u5f55 \u00b7 \u6536\u85cf\u3001\u8fdb\u5ea6\u4e0e\u6587\u4ef6\u5939\u8bbe\u7f6e\u6309\u8d26\u53f7\u5206\u522b\u4fdd\u5b58"

    .line 79
    .line 80
    :goto_6
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public static synthetic b(Lcom/qingying/LoginActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/LoginActivity;->lambda$onCreate$1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/qingying/LoginActivity;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/LoginActivity;->lambda$renderAccounts$4(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/qingying/LoginActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/LoginActivity;->lambda$onCreate$0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private dp(I)I
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 11
    .line 12
    mul-float/2addr p1, v0

    .line 13
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public static synthetic e(Lcom/qingying/LoginActivity;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/LoginActivity;->lambda$onCreate$3(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private synthetic lambda$onCreate$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/LoginActivity;->submit()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iput p1, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/qingying/LoginActivity;->errorText:Landroid/widget/TextView;

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/qingying/LoginActivity;->confirmInput:Landroid/widget/EditText;

    .line 18
    .line 19
    const-string v0, ""

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/qingying/LoginActivity;->applyMode()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private synthetic lambda$onCreate$2(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x6

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/qingying/LoginActivity;->submit()V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method private synthetic lambda$onCreate$3(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x6

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget p1, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/qingying/LoginActivity;->submit()V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method private synthetic lambda$renderAccounts$4(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p2, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/qingying/LoginActivity;->errorText:Landroid/widget/TextView;

    .line 16
    .line 17
    const/16 p2, 0x8

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private renderAccounts()V
    .locals 10

    .line 1
    invoke-static {p0}, Lcom/qingying/AccountStore;->knownAccounts(Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/qingying/LoginActivity;->accountsList:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/qingying/LoginActivity;->accountsBox:Landroid/widget/LinearLayout;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v1, p0, Lcom/qingying/LoginActivity;->accountsBox:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    iget-object v1, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    iget-object v1, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 47
    .line 48
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Lcom/qingying/AccountStore$Account;

    .line 53
    .line 54
    iget-object v4, v4, Lcom/qingying/AccountStore$Account;->email:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    invoke-virtual {v1, v4}, Landroid/widget/EditText;->setSelection(I)V

    .line 70
    .line 71
    .line 72
    iget-object v1, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/view/View;->requestFocus()Z

    .line 75
    .line 76
    .line 77
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    const/4 v4, 0x4

    .line 82
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    :goto_0
    if-ge v3, v1, :cond_2

    .line 87
    .line 88
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Lcom/qingying/AccountStore$Account;

    .line 93
    .line 94
    iget-object v4, v4, Lcom/qingying/AccountStore$Account;->email:Ljava/lang/String;

    .line 95
    .line 96
    new-instance v5, Landroid/widget/TextView;

    .line 97
    .line 98
    invoke-direct {v5, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    const/high16 v6, 0x41500000    # 13.0f

    .line 105
    .line 106
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTextSize(F)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    sget v7, Lcom/qingying/R$color;->text:I

    .line 114
    .line 115
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getColor(I)I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 120
    .line 121
    .line 122
    sget v6, Lcom/qingying/R$drawable;->bg_chip:I

    .line 123
    .line 124
    invoke-virtual {v5, v6}, Landroid/view/View;->setBackgroundResource(I)V

    .line 125
    .line 126
    .line 127
    const/16 v6, 0x10

    .line 128
    .line 129
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setGravity(I)V

    .line 130
    .line 131
    .line 132
    const/16 v6, 0xe

    .line 133
    .line 134
    invoke-direct {p0, v6}, Lcom/qingying/LoginActivity;->dp(I)I

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    const/16 v8, 0xa

    .line 139
    .line 140
    invoke-direct {p0, v8}, Lcom/qingying/LoginActivity;->dp(I)I

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    invoke-direct {p0, v6}, Lcom/qingying/LoginActivity;->dp(I)I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    invoke-direct {p0, v8}, Lcom/qingying/LoginActivity;->dp(I)I

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    invoke-virtual {v5, v7, v9, v6, v8}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 153
    .line 154
    .line 155
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    .line 156
    .line 157
    const/4 v7, -0x1

    .line 158
    const/4 v8, -0x2

    .line 159
    invoke-direct {v6, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 160
    .line 161
    .line 162
    invoke-direct {p0, v2}, Lcom/qingying/LoginActivity;->dp(I)I

    .line 163
    .line 164
    .line 165
    move-result v7

    .line 166
    iput v7, v6, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 167
    .line 168
    invoke-virtual {v5, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 169
    .line 170
    .line 171
    new-instance v6, Lcom/qingying/p;

    .line 172
    .line 173
    const/4 v7, 0x3

    .line 174
    invoke-direct {v6, p0, v4, v7}, Lcom/qingying/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    iget-object v4, p0, Lcom/qingying/LoginActivity;->accountsList:Landroid/widget/LinearLayout;

    .line 181
    .line 182
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 183
    .line 184
    .line 185
    add-int/lit8 v3, v3, 0x1

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_2
    return-void
.end method

.method private submit()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/qingying/LoginActivity;->confirmInput:Landroid/widget/EditText;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget v3, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-ne v3, v4, :cond_0

    .line 35
    .line 36
    invoke-static {p0, v0, v1, v2}, Lcom/qingying/AccountStore;->register(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qingying/AccountStore$Result;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {p0, v0, v1}, Lcom/qingying/AccountStore;->login(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/qingying/AccountStore$Result;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_0
    iget-boolean v1, v0, Lcom/qingying/AccountStore$Result;->ok:Z

    .line 46
    .line 47
    if-nez v1, :cond_1

    .line 48
    .line 49
    iget-object v1, p0, Lcom/qingying/LoginActivity;->errorText:Landroid/widget/TextView;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/qingying/AccountStore$Result;->message:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/qingying/LoginActivity;->errorText:Landroid/widget/TextView;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    iget-boolean v0, v0, Lcom/qingying/AccountStore$Result;->migrated:Z

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    const-string v0, "\u5df2\u628a\u539f\u6709\u6536\u85cf\u3001\u8fdb\u5ea6\u548c\u6587\u4ef6\u5939\u8bbe\u7f6e\u5e26\u5165\u8be5\u8d26\u53f7"

    .line 68
    .line 69
    invoke-static {p0, v0, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 74
    .line 75
    .line 76
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 77
    .line 78
    const-class v1, Lcom/qingying/MainActivity;

    .line 79
    .line 80
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 81
    .line 82
    .line 83
    const v1, 0x10008000

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 93
    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p1, Lcom/qingying/R$layout;->activity_login:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v0, 0x1a

    .line 12
    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/16 v0, 0x10

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    sget p1, Lcom/qingying/R$id;->emailInput:I

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/EditText;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 37
    .line 38
    sget p1, Lcom/qingying/R$id;->passwordInput:I

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroid/widget/EditText;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 47
    .line 48
    sget p1, Lcom/qingying/R$id;->confirmInput:I

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Landroid/widget/EditText;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/qingying/LoginActivity;->confirmInput:Landroid/widget/EditText;

    .line 57
    .line 58
    sget p1, Lcom/qingying/R$id;->errorText:I

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Landroid/widget/TextView;

    .line 65
    .line 66
    iput-object p1, p0, Lcom/qingying/LoginActivity;->errorText:Landroid/widget/TextView;

    .line 67
    .line 68
    sget p1, Lcom/qingying/R$id;->submitBtn:I

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Landroid/widget/TextView;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/qingying/LoginActivity;->submitBtn:Landroid/widget/TextView;

    .line 77
    .line 78
    sget p1, Lcom/qingying/R$id;->switchBtn:I

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Landroid/widget/TextView;

    .line 85
    .line 86
    iput-object p1, p0, Lcom/qingying/LoginActivity;->switchBtn:Landroid/widget/TextView;

    .line 87
    .line 88
    sget p1, Lcom/qingying/R$id;->accountsBox:I

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Landroid/widget/LinearLayout;

    .line 95
    .line 96
    iput-object p1, p0, Lcom/qingying/LoginActivity;->accountsBox:Landroid/widget/LinearLayout;

    .line 97
    .line 98
    sget p1, Lcom/qingying/R$id;->accountsList:I

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Landroid/widget/LinearLayout;

    .line 105
    .line 106
    iput-object p1, p0, Lcom/qingying/LoginActivity;->accountsList:Landroid/widget/LinearLayout;

    .line 107
    .line 108
    invoke-static {p0}, Lcom/qingying/AccountStore;->knownAccounts(Landroid/content/Context;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    iput p1, p0, Lcom/qingying/LoginActivity;->mode:I

    .line 117
    .line 118
    invoke-direct {p0}, Lcom/qingying/LoginActivity;->applyMode()V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/qingying/LoginActivity;->submitBtn:Landroid/widget/TextView;

    .line 122
    .line 123
    new-instance v0, Lcom/qingying/a;

    .line 124
    .line 125
    const/4 v1, 0x0

    .line 126
    invoke-direct {v0, p0, v1}, Lcom/qingying/a;-><init>(Lcom/qingying/LoginActivity;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lcom/qingying/LoginActivity;->switchBtn:Landroid/widget/TextView;

    .line 133
    .line 134
    new-instance v0, Lcom/qingying/a;

    .line 135
    .line 136
    const/4 v1, 0x1

    .line 137
    invoke-direct {v0, p0, v1}, Lcom/qingying/a;-><init>(Lcom/qingying/LoginActivity;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    new-instance p1, Lcom/qingying/LoginActivity$1;

    .line 144
    .line 145
    invoke-direct {p1, p0}, Lcom/qingying/LoginActivity$1;-><init>(Lcom/qingying/LoginActivity;)V

    .line 146
    .line 147
    .line 148
    iget-object v0, p0, Lcom/qingying/LoginActivity;->emailInput:Landroid/widget/EditText;

    .line 149
    .line 150
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 154
    .line 155
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/qingying/LoginActivity;->confirmInput:Landroid/widget/EditText;

    .line 159
    .line 160
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 161
    .line 162
    .line 163
    iget-object p1, p0, Lcom/qingying/LoginActivity;->confirmInput:Landroid/widget/EditText;

    .line 164
    .line 165
    new-instance v0, Lcom/qingying/b;

    .line 166
    .line 167
    const/4 v1, 0x0

    .line 168
    invoke-direct {v0, p0, v1}, Lcom/qingying/b;-><init>(Lcom/qingying/LoginActivity;I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/qingying/LoginActivity;->passwordInput:Landroid/widget/EditText;

    .line 175
    .line 176
    new-instance v0, Lcom/qingying/b;

    .line 177
    .line 178
    const/4 v1, 0x1

    .line 179
    invoke-direct {v0, p0, v1}, Lcom/qingying/b;-><init>(Lcom/qingying/LoginActivity;I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 183
    .line 184
    .line 185
    invoke-direct {p0}, Lcom/qingying/LoginActivity;->renderAccounts()V

    .line 186
    .line 187
    .line 188
    return-void
.end method
