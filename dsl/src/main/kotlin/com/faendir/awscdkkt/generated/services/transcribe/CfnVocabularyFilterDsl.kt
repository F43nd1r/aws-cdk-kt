package com.faendir.awscdkkt.generated.services.transcribe

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.transcribe.CfnVocabularyFilter
import software.amazon.awscdk.services.transcribe.CfnVocabularyFilterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVocabularyFilter(
  id: String,
  props: CfnVocabularyFilterProps,
  initializer: @AwsCdkDsl CfnVocabularyFilter.() -> Unit = {},
): CfnVocabularyFilter = CfnVocabularyFilter(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVocabularyFilter(id: String, initializer: @AwsCdkDsl CfnVocabularyFilter.Builder.() -> Unit = {}): CfnVocabularyFilter = CfnVocabularyFilter.Builder.create(this, id).apply(initializer).build()
