import { Spinner, SpinnerSize } from '@fluentui/react';
// import { centerAlignFullPageStyles } from '../../../helpers/CommonStyles';

export interface FullSpinnerProps {
  label?: string;
}

const DEFAULT_LABEL = 'Loading...';

export const FullSpinner = ({ label }: FullSpinnerProps): JSX.Element => {
  return (
    <div>
      <Spinner label={label || DEFAULT_LABEL} size={SpinnerSize.large} />
    </div>
  );
};

export default FullSpinner;
