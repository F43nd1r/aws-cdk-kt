package com.faendir.awscdkkt.generated.services.transcribe

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.transcribe.CfnVocabulary
import software.amazon.awscdk.services.transcribe.CfnVocabularyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVocabulary(
  id: String,
  props: CfnVocabularyProps,
  initializer: @AwsCdkDsl CfnVocabulary.() -> Unit = {},
): CfnVocabulary = CfnVocabulary(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVocabulary(id: String, initializer: @AwsCdkDsl CfnVocabulary.Builder.() -> Unit = {}): CfnVocabulary = CfnVocabulary.Builder.create(this, id).apply(initializer).build()
