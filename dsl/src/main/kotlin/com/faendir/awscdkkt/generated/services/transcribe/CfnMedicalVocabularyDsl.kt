package com.faendir.awscdkkt.generated.services.transcribe

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.transcribe.CfnMedicalVocabulary
import software.amazon.awscdk.services.transcribe.CfnMedicalVocabularyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMedicalVocabulary(
  id: String,
  props: CfnMedicalVocabularyProps,
  initializer: @AwsCdkDsl CfnMedicalVocabulary.() -> Unit = {},
): CfnMedicalVocabulary = CfnMedicalVocabulary(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMedicalVocabulary(id: String, initializer: @AwsCdkDsl CfnMedicalVocabulary.Builder.() -> Unit = {}): CfnMedicalVocabulary = CfnMedicalVocabulary.Builder.create(this, id).apply(initializer).build()
