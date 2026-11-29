package com.faendir.awscdkkt.generated.services.polly

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.polly.CfnLexicon
import software.amazon.awscdk.services.polly.CfnLexiconProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLexicon(
  id: String,
  props: CfnLexiconProps,
  initializer: @AwsCdkDsl CfnLexicon.() -> Unit = {},
): CfnLexicon = CfnLexicon(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLexicon(id: String, initializer: @AwsCdkDsl CfnLexicon.Builder.() -> Unit = {}): CfnLexicon = CfnLexicon.Builder.create(this, id).apply(initializer).build()
